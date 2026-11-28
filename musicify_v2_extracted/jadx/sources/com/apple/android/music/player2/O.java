package com.apple.android.music.player2;

import com.apple.android.music.ui.modal.b1;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47290c;

    public /* synthetic */ O(int i10, int i11, Object obj, Object obj2) {
        this.f47288a = i11;
        this.f47289b = obj;
        this.f47290c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47288a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                Y.a((p308oi.a) this.f47289b, (p308oi.a) this.f47290c, (InterfaceC6988n) obj, iM);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                com.apple.android.music.ui.modal.D.b((O0.i) this.f47289b, (b1) this.f47290c, (InterfaceC6988n) obj, iM2);
                break;
            default:
                ei.e.a element = (ei.e.a) obj2;
                kotlin.jvm.internal.l.g((Unit) obj, "<unused var>");
                kotlin.jvm.internal.l.g(element, "element");
                kotlin.jvm.internal.D d10 = (kotlin.jvm.internal.D) this.f47290c;
                int i10 = d10.f62967a;
                d10.f62967a = i10 + 1;
                ((p108ei.e[]) this.f47289b)[i10] = element;
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ O(p108ei.e[] eVarArr, kotlin.jvm.internal.D d10) {
        this.f47288a = 2;
        this.f47289b = eVarArr;
        this.f47290c = d10;
    }
}
