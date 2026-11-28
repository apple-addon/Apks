package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3467g0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3467g0(Object obj, int i10) {
        super(0);
        this.f41621a = i10;
        this.f41622b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f41621a) {
            case 0:
                return ((C3459f0) this.f41622b).f41432a;
            default:
                return Float.valueOf(((p482xh.P) this.f41622b).f83965a.f83967a.g());
        }
    }
}
