package com.apple.android.music.radio2;

import p338q8.Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48218c;

    public /* synthetic */ s(Object obj, int i10, Object obj2) {
        this.f48216a = i10;
        this.f48217b = obj;
        this.f48218c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48216a) {
            case 0:
                Me me2 = (Me) this.f48218c;
                Integer numValueOf = Integer.valueOf(me2.f70585b0.getLineCount());
                RadioEpoxyController.M m10 = (RadioEpoxyController.M) this.f48217b;
                m10.f48038b = numValueOf;
                if (m10.f48037a != null) {
                    m10.a(me2);
                }
                break;
            default:
                ((p443vg.z) this.f48217b).a((Dg.h) this.f48218c);
                break;
        }
    }
}
