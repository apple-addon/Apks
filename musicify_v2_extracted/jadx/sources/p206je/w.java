package p206je;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import p283ne.C5538m;
import p384se.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f61172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f61173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f61174c;

    public /* synthetic */ w(boolean z10, String str, v vVar) {
        this.f61172a = z10;
        this.f61173b = str;
        this.f61174c = vVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        v vVar = this.f61174c;
        boolean z10 = this.f61172a;
        String str = this.f61173b;
        String str2 = (z10 || !z.b(str, vVar, true, false).f61135a) ? "not allowed" : "debug cert rejected";
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    C5538m.h(messageDigest);
                    return str2 + ": pkg=" + str + ", sha256=" + c.a(messageDigest.digest(vVar.f61171h)) + ", atk=" + z10 + ", ver=12451000.false";
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        messageDigest = null;
        C5538m.h(messageDigest);
        return str2 + ": pkg=" + str + ", sha256=" + c.a(messageDigest.digest(vVar.f61171h)) + ", atk=" + z10 + ", ver=12451000.false";
    }
}
