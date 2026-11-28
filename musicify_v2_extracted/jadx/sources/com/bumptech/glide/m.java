package com.bumptech.glide;

import com.bumptech.glide.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m<CHILD extends m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        Object obj2 = p059cd.a.f37201a;
        ((m) obj).getClass();
        char[] cArr = p103ed.l.f57242a;
        return obj2.equals(obj2);
    }

    public int hashCode() {
        return p059cd.a.f37201a.hashCode();
    }
}
