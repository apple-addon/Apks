package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.InterfaceC0710q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12958W0 implements InterfaceC21239r<InterfaceC0710q, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibrarySections f45760a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryState f45761b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10979g f45762c;

    public C12958W0(LibrarySections librarySections, LibraryState libraryState, C10979g c10979g) {
        this.f45760a = librarySections;
        this.f45761b = libraryState;
        this.f45762c = c10979g;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC0710q interfaceC0710q, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC0710q ReorderableItem = interfaceC0710q;
        bool.getClass();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(ReorderableItem) ? 4 : 2;
        }
        if ((iIntValue & 131) == 130 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(179295239);
            C10979g c10979g = this.f45762c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c10979g);
            LibrarySections librarySections = this.f45760a;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(librarySections);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C12956V0(c10979g, librarySections);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C13039v0.m16777f(ReorderableItem, librarySections, this.f45761b, (InterfaceC21222a) objMo31795A, interfaceC25604n2, iIntValue & 14);
        }
        return Unit.f64582a;
    }
}
