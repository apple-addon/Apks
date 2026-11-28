package hk;

import ai.C8537n;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18802A;
import p660gk.C18809d;
import p660gk.C18811f;
import p660gk.C18830y;

/* JADX INFO: renamed from: hk.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18981N extends C18977J {

    /* JADX INFO: renamed from: h */
    public String f60848h;

    /* JADX INFO: renamed from: j */
    public boolean f60849j;

    public C18981N() {
        throw null;
    }

    @Override // hk.C18977J, hk.AbstractC18999e
    /* JADX INFO: renamed from: C */
    public final AbstractC18817l mo25172C() {
        return new C18830y(this.f60839g);
    }

    @Override // hk.C18977J, hk.AbstractC18999e
    /* JADX INFO: renamed from: F */
    public final void mo25173F(AbstractC18817l element, String key) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(element, "element");
        if (!this.f60849j) {
            LinkedHashMap linkedHashMap = this.f60839g;
            String str = this.f60848h;
            if (str == null) {
                C19981l.m26531m("tag");
                throw null;
            }
            linkedHashMap.put(str, element);
            this.f60849j = true;
            return;
        }
        if (element instanceof AbstractC18803B) {
            this.f60848h = ((AbstractC18803B) element).mo25048d();
            this.f60849j = false;
        } else {
            if (element instanceof C18830y) {
                throw C4303q.m6504c(C18802A.f60453b);
            }
            if (!(element instanceof C18809d)) {
                throw new C8537n();
            }
            throw C4303q.m6504c(C18811f.f60466b);
        }
    }
}
