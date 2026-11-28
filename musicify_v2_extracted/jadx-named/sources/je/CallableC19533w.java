package je;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import ne.C20856m;
import se.C23189c;

/* JADX INFO: renamed from: je.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC19533w implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f62761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62762b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC19532v f62763c;

    public /* synthetic */ CallableC19533w(boolean z10, String str, BinderC19532v binderC19532v) {
        this.f62761a = z10;
        this.f62762b = str;
        this.f62763c = binderC19532v;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        BinderC19532v binderC19532v = this.f62763c;
        boolean z10 = this.f62761a;
        String str = this.f62762b;
        String str2 = (z10 || !C19536z.m25903b(str, binderC19532v, true, false).f62724a) ? "not allowed" : "debug cert rejected";
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    C20856m.m27427h(messageDigest);
                    return str2 + ": pkg=" + str + ", sha256=" + C23189c.m29488a(messageDigest.digest(binderC19532v.f62760h)) + ", atk=" + z10 + ", ver=12451000.false";
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        messageDigest = null;
        C20856m.m27427h(messageDigest);
        return str2 + ": pkg=" + str + ", sha256=" + C23189c.m29488a(messageDigest.digest(binderC19532v.f62760h)) + ", atk=" + z10 + ", ver=12451000.false";
    }
}
