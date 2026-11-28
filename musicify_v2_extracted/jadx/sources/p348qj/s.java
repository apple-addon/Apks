package p348qj;

import Yi.p;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f74476a = new a();

        @Override // p348qj.s
        public final AbstractC6333z a(p proto, String flexibleId, H lowerBound, H upperBound) {
            l.g(proto, "proto");
            l.g(flexibleId, "flexibleId");
            l.g(lowerBound, "lowerBound");
            l.g(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    AbstractC6333z a(p pVar, String str, H h3, H h10);
}
