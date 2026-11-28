package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15367D;
import com.apple.android.music.p586ui.modal.C15417b1;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13942O implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48569b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48570c;

    public /* synthetic */ C13942O(int i10, int i11, Object obj, Object obj2) {
        this.f48568a = i11;
        this.f48569b = obj;
        this.f48570c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f48568a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C13951Y.m17546a((InterfaceC21222a) this.f48569b, (InterfaceC21222a) this.f48570c, (InterfaceC25604n) obj, iM16738m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C15367D.m19248b((InterfaceC4280i) this.f48569b, (C15417b1) this.f48570c, (InterfaceC25604n) obj, iM16738m2);
                break;
            default:
                InterfaceC18310e.a element = (InterfaceC18310e.a) obj2;
                C19981l.m26525g((Unit) obj, "<unused var>");
                C19981l.m26525g(element, "element");
                C19962D c19962d = (C19962D) this.f48570c;
                int i10 = c19962d.f64585a;
                c19962d.f64585a = i10 + 1;
                ((InterfaceC18310e[]) this.f48569b)[i10] = element;
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C13942O(InterfaceC18310e[] interfaceC18310eArr, C19962D c19962d) {
        this.f48568a = 2;
        this.f48569b = interfaceC18310eArr;
        this.f48570c = c19962d;
    }
}
