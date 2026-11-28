package com.apple.android.music.browse;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p331q0.W0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f38379c;

    public /* synthetic */ k(Object obj, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f38377a = i11;
        this.f38378b = obj;
        this.f38379c = interfaceC2826f;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f38377a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((m) this.f38378b).a((p308oi.l) this.f38379c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(49));
                break;
            default:
                W0.a((H0.h) this.f38378b, (H0.h) this.f38379c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
