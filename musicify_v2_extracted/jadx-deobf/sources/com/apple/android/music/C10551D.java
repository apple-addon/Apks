package com.apple.android.music;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication", m24904f = "AppleMusicApplication.kt", m24905l = {891, 916, 917, 918}, m24906m = "onSubscriptionStatusChange")
public final class C10551D extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AppleMusicApplication f38535a;

    /* JADX INFO: renamed from: b */
    public int f38536b;

    /* JADX INFO: renamed from: c */
    public boolean f38537c;

    /* JADX INFO: renamed from: d */
    public boolean f38538d;

    /* JADX INFO: renamed from: e */
    public boolean f38539e;

    /* JADX INFO: renamed from: f */
    public boolean f38540f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f38541g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AppleMusicApplication f38542h;

    /* JADX INFO: renamed from: j */
    public int f38543j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10551D(AppleMusicApplication appleMusicApplication, Continuation<? super C10551D> continuation) {
        super(continuation);
        this.f38542h = appleMusicApplication;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f38541g = obj;
        this.f38543j |= Integer.MIN_VALUE;
        return AppleMusicApplication.m15182b(this.f38542h, null, this);
    }
}
