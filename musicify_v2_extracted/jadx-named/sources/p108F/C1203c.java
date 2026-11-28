package p108F;

import la.C20236f0;
import p634f5.C18396e;

/* JADX INFO: renamed from: F.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1203c<E> {

    /* JADX INFO: renamed from: a */
    public E[] f3601a;

    /* JADX INFO: renamed from: b */
    public int f3602b;

    /* JADX INFO: renamed from: c */
    public int f3603c;

    /* JADX INFO: renamed from: d */
    public int f3604d;

    /* JADX INFO: renamed from: a */
    public final void m2100a(C18396e c18396e) {
        E[] eArr = this.f3601a;
        int i10 = this.f3603c;
        eArr[i10] = c18396e;
        int i11 = this.f3604d & (i10 + 1);
        this.f3603c = i11;
        int i12 = this.f3602b;
        if (i11 == i12) {
            int length = eArr.length;
            int i13 = length - i12;
            int i14 = length << 1;
            if (i14 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            E[] eArr2 = (E[]) new Object[i14];
            C20236f0.m26725g(0, i12, length, eArr, eArr2);
            C20236f0.m26725g(i13, 0, this.f3602b, this.f3601a, eArr2);
            this.f3601a = eArr2;
            this.f3602b = 0;
            this.f3603c = length;
            this.f3604d = i14 - 1;
        }
    }
}
