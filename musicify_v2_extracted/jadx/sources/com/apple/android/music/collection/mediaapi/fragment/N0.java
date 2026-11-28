package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38801a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f38805e;

    public /* synthetic */ N0(O0.i iVar, p506z0.T t9, H0.h hVar, int i10) {
        this.f38803c = iVar;
        this.f38804d = t9;
        this.f38805e = hVar;
        this.f38802b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f38804d;
        Object obj4 = this.f38803c;
        InterfaceC2826f interfaceC2826f = this.f38805e;
        switch (this.f38801a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                ((Integer) obj2).getClass();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj4;
                playlistEditFragment.t1((p337q7.k) obj3, this.f38802b, (p308oi.a) interfaceC2826f, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(385));
                break;
            default:
                ((Integer) obj2).getClass();
                O0.i iVar = (O0.i) obj4;
                p506z0.T t9 = (p506z0.T) obj3;
                p172i0.g.a(iVar, t9, (H0.h) interfaceC2826f, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(this.f38802b | 1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ N0(PlaylistEditFragment playlistEditFragment, p337q7.k kVar, int i10, p308oi.a aVar, int i11) {
        this.f38803c = playlistEditFragment;
        this.f38804d = kVar;
        this.f38802b = i10;
        this.f38805e = aVar;
    }
}
