package androidx.credentials.playservices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.gms.internal.cast.C16753g0;
import java.util.Set;
import je.C19514d;
import ke.AbstractC19925f;
import ke.C19920a;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p027B5.C0242c;
import p046C2.C0475a;
import p046C2.C0476b;
import p046C2.C0477c;
import p046C2.C0478d;
import p046C2.C0479e;
import p046C2.C0480f;
import p046C2.C0481g;
import p046C2.C0482h;
import p046C2.C0483i;
import p046C2.C0484j;
import p046C2.C0485k;
import p046C2.C0486l;
import p068D2.C0772a;
import p102Ee.C1072d;
import p102Ee.C1074f;
import p102Ee.C1075g;
import p102Ee.C1080l;
import p102Ee.C1082n;
import p106Ei.C1151k0;
import p452Ve.C7190F;
import p452Ve.C7203m;
import p452Ve.ExecutorC7189E;
import p490Xd.C7808a;
import p490Xd.C7811d;
import p490Xd.C7812e;
import p490Xd.C7817j;
import p490Xd.C7826s;
import p750le.AbstractC20376p;
import p955xe.C25112a;
import p997ze.C25888j;
import ye.C25395a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/credentials/playservices/HiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, m26488k = 1, m26489mv = {1, 9, 0}, m26491xi = 48)
public class HiddenActivity extends Activity {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f30998c = 0;

    /* JADX INFO: renamed from: a */
    public ResultReceiver f30999a;

    /* JADX INFO: renamed from: b */
    public boolean f31000b;

    /* JADX INFO: renamed from: a */
    public final void m11668a(ResultReceiver resultReceiver, String str, String str2) {
        Set<Integer> set = C0772a.f2538a;
        C0772a.a.m1403a(resultReceiver, str, str2);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        ResultReceiver resultReceiver = this.f30999a;
        if (resultReceiver != null) {
            Set<Integer> set = C0772a.f2538a;
            C0772a.a.m1404b(resultReceiver, i10, i11, intent);
        }
        this.f31000b = false;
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
        this.f30999a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f31000b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f31000b) {
            return;
        }
        if (stringExtra != null) {
            C7190F c7190fM26404d = null;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        C7808a c7808a = (C7808a) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c7808a != null) {
                            C1080l c1080l = new C1080l((Activity) this, new C7826s());
                            new C7808a.d(false);
                            new C7808a.a(false, null, null, true, null, null, false);
                            new C7808a.c(false, null, null);
                            new C7808a.b(false, null);
                            C7808a.a aVar = c7808a.f26674b;
                            C20856m.m27427h(aVar);
                            C7808a.d dVar = c7808a.f26673a;
                            C20856m.m27427h(dVar);
                            C7808a.c cVar = c7808a.f26678f;
                            C20856m.m27427h(cVar);
                            C7808a.b bVar = c7808a.f26679g;
                            C20856m.m27427h(bVar);
                            C7808a c7808a2 = new C7808a(dVar, aVar, c1080l.f3385l, c7808a.f26676d, c7808a.f26677e, cVar, bVar, c7808a.f26680h);
                            AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                            aVarM26842a.f66092c = new C19514d[]{new C19514d("auth_api_credentials_begin_sign_in", 8L)};
                            aVarM26842a.f66090a = new C1074f(c1080l, c7808a2);
                            aVarM26842a.f66091b = false;
                            aVarM26842a.f66093d = 1553;
                            c7190fM26404d = c1080l.m26404d(0, aVarM26842a.m26843a());
                            C0481g c0481g = new C0481g(new C0483i(this, intExtra));
                            c7190fM26404d.getClass();
                            ExecutorC7189E executorC7189E = C7203m.f24507a;
                            c7190fM26404d.mo9667g(executorC7189E, c0481g);
                            c7190fM26404d.mo9665e(executorC7189E, new C0482h(this));
                        }
                        if (c7190fM26404d == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        C25888j c25888j = (C25888j) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c25888j != null) {
                            int i11 = C25112a.f85678a;
                            C19920a.d.c cVar2 = C19920a.d.f64473G;
                            C1151k0 c1151k0 = new C1151k0(9);
                            Looper mainLooper = getMainLooper();
                            C20856m.m27428i(mainLooper, "Looper must not be null.");
                            C25395a c25395a = new C25395a(this, this, C25395a.f87154l, cVar2, new AbstractC19925f.a(c1151k0, mainLooper));
                            AbstractC20376p.a aVarM26842a2 = AbstractC20376p.m26842a();
                            aVarM26842a2.f66090a = new C16753g0(c25395a, c25888j);
                            aVarM26842a2.f66093d = 5407;
                            c7190fM26404d = c25395a.m26404d(0, aVarM26842a2.m26843a());
                            C0475a c0475a = new C0475a(new C0485k(this, intExtra2), i10);
                            c7190fM26404d.getClass();
                            ExecutorC7189E executorC7189E2 = C7203m.f24507a;
                            c7190fM26404d.mo9667g(executorC7189E2, c0475a);
                            c7190fM26404d.mo9665e(executorC7189E2, new C0476b(this, i10));
                        }
                        if (c7190fM26404d == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        C7812e c7812e = (C7812e) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c7812e != null) {
                            C1072d c1072d = new C1072d(this, new C7817j());
                            C7812e c7812e2 = new C7812e(c7812e.f26702a, c1072d.f3376l, c7812e.f26704c);
                            AbstractC20376p.a aVarM26842a3 = AbstractC20376p.m26842a();
                            aVarM26842a3.f66092c = new C19514d[]{C1082n.f3387a};
                            aVarM26842a3.f66090a = new C0242c(c1072d, c7812e2);
                            aVarM26842a3.f66091b = false;
                            aVarM26842a3.f66093d = CFTypes.kCFStringEncodingASCII;
                            c7190fM26404d = c1072d.m26404d(0, aVarM26842a3.m26843a());
                            C0477c c0477c = new C0477c(new C0484j(this, intExtra3), i10);
                            c7190fM26404d.getClass();
                            ExecutorC7189E executorC7189E3 = C7203m.f24507a;
                            c7190fM26404d.mo9667g(executorC7189E3, c0477c);
                            c7190fM26404d.mo9665e(executorC7189E3, new C0478d(this));
                        }
                        if (c7190fM26404d == null) {
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        C7811d c7811d = (C7811d) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c7811d != null) {
                            C1080l c1080l2 = new C1080l((Activity) this, new C7826s());
                            String str = c7811d.f26696a;
                            C20856m.m27427h(str);
                            C7811d c7811d2 = new C7811d(str, c7811d.f26697b, c1080l2.f3385l, c7811d.f26699d, c7811d.f26700e, c7811d.f26701f);
                            AbstractC20376p.a aVarM26842a4 = AbstractC20376p.m26842a();
                            aVarM26842a4.f66092c = new C19514d[]{C1082n.f3388b};
                            aVarM26842a4.f66090a = new C1075g(c1080l2, c7811d2);
                            aVarM26842a4.f66093d = 1555;
                            c7190fM26404d = c1080l2.m26404d(0, aVarM26842a4.m26843a());
                            C0479e c0479e = new C0479e(new C0486l(this, intExtra4), 0);
                            c7190fM26404d.getClass();
                            ExecutorC7189E executorC7189E4 = C7203m.f24507a;
                            c7190fM26404d.mo9667g(executorC7189E4, c0479e);
                            c7190fM26404d.mo9665e(executorC7189E4, new C0480f(this));
                        }
                        if (c7190fM26404d == null) {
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
        C19981l.m26525g(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f31000b);
        super.onSaveInstanceState(outState);
    }
}
