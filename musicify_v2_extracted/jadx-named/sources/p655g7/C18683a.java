package p655g7;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p974yb.C25371c;
import p974yb.C25372d;

/* JADX INFO: renamed from: g7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18683a {

    /* JADX INFO: renamed from: a */
    public final C25371c f60206a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C25372d, Unit> f60207b;

    /* JADX INFO: renamed from: c */
    public final C18684b.a f60208c;

    /* JADX INFO: renamed from: d */
    public final Bundle f60209d;

    public C18683a() {
        throw null;
    }

    public C18683a(C25371c c25371c, InterfaceC21233l interfaceC21233l, C18684b.a aVar, Bundle bundle, int i10) {
        aVar = (i10 & 4) != 0 ? C18684b.a.ORGANIC : aVar;
        bundle = (i10 & 16) != 0 ? null : bundle;
        this.f60206a = c25371c;
        this.f60207b = interfaceC21233l;
        this.f60208c = aVar;
        this.f60209d = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18683a)) {
            return false;
        }
        C18683a c18683a = (C18683a) obj;
        return C19981l.m26521c(this.f60206a, c18683a.f60206a) && C19981l.m26521c(this.f60207b, c18683a.f60207b) && this.f60208c == c18683a.f60208c && C19981l.m26521c(this.f60209d, c18683a.f60209d);
    }

    public final int hashCode() {
        int iHashCode = (this.f60207b.hashCode() + (this.f60206a.hashCode() * 31)) * 31;
        C18684b.a aVar = this.f60208c;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 961;
        Bundle bundle = this.f60209d;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "ProtocolDialogState(dialogToShow=" + this.f60206a + ", dialogActionCallback=" + this.f60207b + ", dialogContext=" + this.f60208c + ", commerceUiActionCallback=null, signInBundle=" + this.f60209d + ")";
    }
}
