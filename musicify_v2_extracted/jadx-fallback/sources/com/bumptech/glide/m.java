package com.bumptech.glide;

import com.bumptech.glide.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m<CHILD extends com.bumptech.glide.m<CHILD, TranscodeType>, TranscodeType> implements java.lang.Cloneable {
    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    public final CHILD a() {
            r1 = this;
            java.lang.Object r1 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L7
            com.bumptech.glide.m r1 = (com.bumptech.glide.m) r1     // Catch: java.lang.CloneNotSupportedException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
    }

    public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.bumptech.glide.m r0 = r0.a()
            return r0
    }

    public boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.bumptech.glide.m
            if (r0 == 0) goto L12
            com.bumptech.glide.m r1 = (com.bumptech.glide.m) r1
            cd.a$a r0 = p059cd.a.f37201a
            r1.getClass()
            char[] r1 = p103ed.l.f57242a
            boolean r0 = r0.equals(r0)
            return r0
        L12:
            r0 = 0
            return r0
    }

    public int hashCode() {
            r0 = this;
            cd.a$a r0 = p059cd.a.f37201a
            int r0 = r0.hashCode()
            return r0
    }
}
