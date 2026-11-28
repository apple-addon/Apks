package androidx.credentials.playservices;

import B5.c;
import C2.b;
import C2.g;
import C2.h;
import C2.i;
import C2.k;
import D2.a;
import Ee.d;
import Ee.f;
import Ee.l;
import Ee.n;
import Ei.k0;
import Ve.E;
import Ve.F;
import Ve.m;
import Xd.e;
import Xd.j;
import Xd.s;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.gms.internal.cast.C4401g0;
import java.util.Set;
import kotlin.Metadata;
import p206je.C5157d;
import p245le.AbstractC5411p;
import p283ne.C5538m;
import p519ze.C7094j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/credentials/playservices/HiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class HiddenActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f30545c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ResultReceiver f30546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30547b;

    public final void a(ResultReceiver resultReceiver, String str, String str2) {
        Set<Integer> set = a.f2539a;
        a.C0025a.a(resultReceiver, str, str2);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        ResultReceiver resultReceiver = this.f30546a;
        if (resultReceiver != null) {
            Set<Integer> set = a.f2539a;
            a.C0025a.b(resultReceiver, i10, i11, intent);
        }
        this.f30547b = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = 0;
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f30546a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f30547b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f30547b) {
            return;
        }
        if (stringExtra != null) {
            F fD = null;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        Xd.a aVar = (Xd.a) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (aVar != null) {
                            l lVar = new l((Activity) this, new s());
                            new Xd.a.d(false);
                            new Xd.a.C0278a(false, null, null, true, null, null, false);
                            new Xd.a.c(false, null, null);
                            new Xd.a.b(false, null);
                            Xd.a.C0278a c0278a = aVar.f26321b;
                            C5538m.h(c0278a);
                            Xd.a.d dVar = aVar.f26320a;
                            C5538m.h(dVar);
                            Xd.a.c cVar = aVar.f26325f;
                            C5538m.h(cVar);
                            Xd.a.b bVar = aVar.f26326g;
                            C5538m.h(bVar);
                            Xd.a aVar2 = new Xd.a(dVar, c0278a, lVar.l, aVar.f26323d, aVar.f26324e, cVar, bVar, aVar.f26327h);
                            AbstractC5411p.a aVarA = AbstractC5411p.a();
                            aVarA.f64448c = new C5157d[]{new C5157d("auth_api_credentials_begin_sign_in", 8L)};
                            aVarA.f64446a = new f(lVar, aVar2);
                            aVarA.f64447b = false;
                            aVarA.f64449d = 1553;
                            fD = lVar.d(0, aVarA.a());
                            g gVar = new g(new i(this, intExtra));
                            fD.getClass();
                            E e10 = m.f24188a;
                            fD.g(e10, gVar);
                            fD.e(e10, new h(this));
                        }
                        if (fD == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        C7094j c7094j = (C7094j) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c7094j != null) {
                            int i11 = p479xe.a.f83822a;
                            ke.a.d.c cVar2 = ke.a.d.f62857G;
                            k0 k0Var = new k0(9);
                            Looper mainLooper = getMainLooper();
                            C5538m.i(mainLooper, "Looper must not be null.");
                            p499ye.a aVar3 = new p499ye.a(this, this, p499ye.a.l, cVar2, new ke.f.a(k0Var, mainLooper));
                            AbstractC5411p.a aVarA2 = AbstractC5411p.a();
                            aVarA2.f64446a = new C4401g0(aVar3, c7094j);
                            aVarA2.f64449d = 5407;
                            fD = aVar3.d(0, aVarA2.a());
                            C2.a aVar4 = new C2.a(new k(this, intExtra2), i10);
                            fD.getClass();
                            E e11 = m.f24188a;
                            fD.g(e11, aVar4);
                            fD.e(e11, new b(this, i10));
                        }
                        if (fD == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        e eVar = (e) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (eVar != null) {
                            d dVar2 = new d(this, new j());
                            e eVar2 = new e(eVar.f26349a, dVar2.l, eVar.f26351c);
                            AbstractC5411p.a aVarA3 = AbstractC5411p.a();
                            aVarA3.f64448c = new C5157d[]{n.f3379a};
                            aVarA3.f64446a = new c(dVar2, eVar2);
                            aVarA3.f64447b = false;
                            aVarA3.f64449d = CFTypes.kCFStringEncodingASCII;
                            fD = dVar2.d(0, aVarA3.a());
                            C2.c cVar3 = new C2.c(new C2.j(this, intExtra3), i10);
                            fD.getClass();
                            E e12 = m.f24188a;
                            fD.g(e12, cVar3);
                            fD.e(e12, new C2.d(this));
                        }
                        if (fD == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        Xd.d dVar3 = (Xd.d) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (dVar3 != null) {
                            l lVar2 = new l((Activity) this, new s());
                            String str = dVar3.f26343a;
                            C5538m.h(str);
                            Xd.d dVar4 = new Xd.d(str, dVar3.f26344b, lVar2.l, dVar3.f26346d, dVar3.f26347e, dVar3.f26348f);
                            AbstractC5411p.a aVarA4 = AbstractC5411p.a();
                            aVarA4.f64448c = new C5157d[]{n.f3380b};
                            aVarA4.f64446a = new Ee.g(lVar2, dVar4);
                            aVarA4.f64449d = 1555;
                            fD = lVar2.d(0, aVarA4.a());
                            C2.e eVar3 = new C2.e(new C2.l(this, intExtra4), 0);
                            fD.getClass();
                            E e13 = m.f24188a;
                            fD.g(e13, eVar3);
                            fD.e(e13, new C2.f(this));
                        }
                        if (fD == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f30547b);
        super.onSaveInstanceState(outState);
    }
}
