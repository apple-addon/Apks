package com.apple.android.music.library3;

import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3698m implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44728b;

    public C3698m(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f44727a = libraryComposeContentFragment;
        this.f44728b = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = LibraryComposeContentFragment.f44381U;
            this.f44727a.v1((List) this.f44728b.getValue(), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
