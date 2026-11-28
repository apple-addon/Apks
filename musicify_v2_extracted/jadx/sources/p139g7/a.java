package p139g7;

import android.os.Bundle;
import kotlin.Unit;
import p308oi.l;
import p496yb.c;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f58651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<d, Unit> f58652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a f58653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f58654d;

    public a() {
        throw null;
    }

    public a(c cVar, l lVar, b.a aVar, Bundle bundle, int i10) {
        aVar = (i10 & 4) != 0 ? b.a.ORGANIC : aVar;
        bundle = (i10 & 16) != 0 ? null : bundle;
        this.f58651a = cVar;
        this.f58652b = lVar;
        this.f58653c = aVar;
        this.f58654d = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.l.c(this.f58651a, aVar.f58651a) && kotlin.jvm.internal.l.c(this.f58652b, aVar.f58652b) && this.f58653c == aVar.f58653c && kotlin.jvm.internal.l.c(this.f58654d, aVar.f58654d);
    }

    public final int hashCode() {
        int iHashCode = (this.f58652b.hashCode() + (this.f58651a.hashCode() * 31)) * 31;
        b.a aVar = this.f58653c;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 961;
        Bundle bundle = this.f58654d;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "ProtocolDialogState(dialogToShow=" + this.f58651a + ", dialogActionCallback=" + this.f58652b + ", dialogContext=" + this.f58653c + ", commerceUiActionCallback=null, signInBundle=" + this.f58654d + ")";
    }
}
