package com.jet.assignment.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Rating {

    protected Rating() {};
    
    private Long count;
    private Integer star;

    public Long getCount() {
        return this.count;
    }

    public Integer getStar() {
        return this.star;
    }

    public void setCount(Long newCount) {
        this.count = newCount;
    }

    public void setStar(Integer newStar) {
        this.star= newStar;
    }

}
