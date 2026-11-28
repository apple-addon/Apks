package p258M5;

import androidx.work.AbstractC9554c;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: M5.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3642u extends AbstractC3617E {

    /* JADX INFO: renamed from: M5.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3617E.a<a, C3642u> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends AbstractC9554c> workerClass) {
            super(workerClass);
            C19981l.m26525g(workerClass, "workerClass");
        }

        @Override // p258M5.AbstractC3617E.a
        /* JADX INFO: renamed from: b */
        public final AbstractC3617E mo5625b() {
            return new C3642u(this.f12395a, this.f12396b, this.f12397c);
        }

        @Override // p258M5.AbstractC3617E.a
        /* JADX INFO: renamed from: c */
        public final AbstractC3617E.a mo5626c() {
            return this;
        }
    }
}
