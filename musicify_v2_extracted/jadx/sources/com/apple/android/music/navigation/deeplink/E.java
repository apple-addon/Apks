package com.apple.android.music.navigation.deeplink;

import Nj.Q0;
import Nj.S0;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.model.CollectionItemView;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f45573a = new E();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f45574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CollectionItemView f45576c;

        public a(String str, String str2, CollectionItemView collectionItemView) {
            this.f45574a = str;
            this.f45575b = str2;
            this.f45576c = collectionItemView;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f45574a, aVar.f45574a) && kotlin.jvm.internal.l.c(this.f45575b, aVar.f45575b) && kotlin.jvm.internal.l.c(this.f45576c, aVar.f45576c);
        }

        public final int hashCode() {
            return this.f45576c.hashCode() + J3.C.a(this.f45574a.hashCode() * 31, 31, this.f45575b);
        }

        public final String toString() {
            return "ParentAlbum(id=" + this.f45574a + ", href=" + this.f45575b + ", song=" + this.f45576c + ")";
        }
    }

    static {
        kotlin.jvm.internal.G.f62970a.b(E.class).i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ActivityC2871t activityC2871t, p150gi.c cVar) {
        G g10;
        if (cVar instanceof G) {
            g10 = (G) cVar;
            int i10 = g10.f45582c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                g10.f45582c = i10 - Integer.MIN_VALUE;
            } else {
                g10 = new G(this, cVar);
            }
        } else {
            g10 = new G(this, cVar);
        }
        Object objB = g10.f45580a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = g10.f45582c;
        try {
            try {
                if (i11 == 0) {
                    p020ai.r.b(objB);
                    H h3 = new H(str, activityC2871t, null);
                    g10.f45582c = 1;
                    objB = S0.b(30000L, h3, g10);
                    if (objB == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(objB);
                }
                return (a) objB;
            } catch (Q0 | Exception unused) {
                return null;
            }
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
