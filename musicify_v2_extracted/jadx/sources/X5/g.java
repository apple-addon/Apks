package X5;

import D1.v;
import android.content.Context;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f25803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p178i6.c f25804b = p276n6.f.f65739a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public t f25805c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f25806d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p276n6.j f25807e = new p276n6.j();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public v f25808f = null;

        public a(Context context) {
            this.f25803a = context.getApplicationContext();
        }

        public final n a() {
            t tVarB = p020ai.l.b(new d(this));
            t tVarB2 = p020ai.l.b(new e(this));
            t tVarB3 = this.f25805c;
            if (tVarB3 == null) {
                tVarB3 = p020ai.l.b(f.f25802a);
            }
            t tVar = tVarB3;
            b bVar = this.f25806d;
            if (bVar == null) {
                bVar = new b();
            }
            return new n(this.f25803a, this.f25804b, tVarB, tVarB2, tVar, bVar, this.f25807e, this.f25808f);
        }
    }

    p178i6.c a();

    Object b(p178i6.g gVar, p150gi.c cVar);
}
