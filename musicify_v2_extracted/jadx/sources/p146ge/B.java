package p146ge;

import Ve.F;
import android.content.Context;
import p038be.A;
import p206je.C5157d;
import p227ke.a;
import p227ke.f;
import p245le.AbstractC5411p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends f {
    public static final a l = new a("CastApi.API", new w(), new a.g());

    public B(Context context) {
        super(context, null, l, a.d.f62857G, f.a.f62878c);
    }

    public final F e(String[] strArr) {
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new A(this, strArr);
        aVarA.f64448c = new C5157d[]{A.f35896b};
        aVarA.f64447b = false;
        aVarA.f64449d = 8425;
        return d(0, aVarA.a());
    }
}
