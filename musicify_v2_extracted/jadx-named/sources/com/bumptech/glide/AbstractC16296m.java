package com.bumptech.glide;

import cd.C10284a;
import com.bumptech.glide.AbstractC16296m;
import p622ed.C18279l;

/* JADX INFO: renamed from: com.bumptech.glide.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16296m<CHILD extends AbstractC16296m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC16296m)) {
            return false;
        }
        Object obj2 = C10284a.f37780a;
        ((AbstractC16296m) obj).getClass();
        char[] cArr = C18279l.f58759a;
        return obj2.equals(obj2);
    }

    public int hashCode() {
        return C10284a.f37780a.hashCode();
    }
}
