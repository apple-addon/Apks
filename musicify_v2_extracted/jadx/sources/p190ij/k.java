package p190ij;

import Ei.D;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends g<Unit> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f59909b;

        public a(String str) {
            super(Unit.f62964a);
            this.f59909b = str;
        }

        @Override // p190ij.g
        public final AbstractC6333z a(D module) {
            l.g(module, "module");
            return wj.l.c(wj.k.ERROR_CONSTANT_VALUE, this.f59909b);
        }

        @Override // p190ij.g
        public final String toString() {
            return this.f59909b;
        }
    }

    @Override // p190ij.g
    public final Unit b() {
        throw new UnsupportedOperationException();
    }
}
