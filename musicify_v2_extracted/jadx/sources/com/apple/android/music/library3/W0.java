package com.apple.android.music.library3;

import Ck.InterfaceC1032q;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements p308oi.r<InterfaceC1032q, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibrarySections f44530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryState f44531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3282g f44532c;

    public W0(LibrarySections librarySections, LibraryState libraryState, C3282g c3282g) {
        this.f44530a = librarySections;
        this.f44531b = libraryState;
        this.f44532c = c3282g;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1032q interfaceC1032q, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1032q ReorderableItem = interfaceC1032q;
        bool.getClass();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(ReorderableItem) ? 4 : 2;
        }
        if ((iIntValue & 131) == 130 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(179295239);
            C3282g c3282g = this.f44532c;
            boolean zO = interfaceC6988n2.O(c3282g);
            LibrarySections librarySections = this.f44530a;
            boolean zO2 = zO | interfaceC6988n2.O(librarySections);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new V0(c3282g, librarySections);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            C3716v0.f(ReorderableItem, librarySections, this.f44531b, (p308oi.a) objA, interfaceC6988n2, iIntValue & 14);
        }
        return Unit.f62964a;
    }
}
