package hk;

import gk.C5006d;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f59286h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59287j;

    public N() {
        throw null;
    }

    @Override // hk.J, hk.AbstractC5023e
    public final gk.l C() {
        return new gk.y(this.f59278g);
    }

    @Override // hk.J, hk.AbstractC5023e
    public final void F(gk.l element, String key) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(element, "element");
        if (!this.f59287j) {
            LinkedHashMap linkedHashMap = this.f59278g;
            String str = this.f59286h;
            if (str == null) {
                kotlin.jvm.internal.l.m("tag");
                throw null;
            }
            linkedHashMap.put(str, element);
            this.f59287j = true;
            return;
        }
        if (element instanceof gk.B) {
            this.f59286h = ((gk.B) element).d();
            this.f59287j = false;
        } else {
            if (element instanceof gk.y) {
                throw O1.q.c(gk.A.f58893b);
            }
            if (!(element instanceof C5006d)) {
                throw new p020ai.n();
            }
            throw O1.q.c(gk.f.f58906b);
        }
    }
}
