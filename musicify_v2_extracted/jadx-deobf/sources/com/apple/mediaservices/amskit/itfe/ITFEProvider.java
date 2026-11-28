package com.apple.mediaservices.amskit.itfe;

import bi.C10076o;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p078Dc.C0844a;
import p128Fj.C1471t;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\fJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\fJ\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;", "", "provider", "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "getITFEs", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "", "enableITFE", "", "itfe", "enableITFEs", "itfes", "disableITFE", "disableITFEs", "clearITFEs", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ITFEProvider {
    private final com.apple.mediaservices.amskit.bindings.ITFEProvider provider;

    private ITFEProvider(com.apple.mediaservices.amskit.bindings.ITFEProvider iTFEProvider) {
        this.provider = iTFEProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getITFEs$lambda$0(StringVector stringVector) {
        C19981l.m26522d(stringVector);
        return C1471t.m2521M(StringVectorUtilsKt.asSequence(stringVector));
    }

    public final Expected<Unit> clearITFEs() {
        return this.provider.clearITFEs().toExpected();
    }

    public final Expected<Unit> disableITFE(String itfe) {
        C19981l.m26525g(itfe, "itfe");
        return this.provider.disableITFE(itfe).toExpected();
    }

    public final Expected<Unit> disableITFEs(List<String> itfes) throws Exception {
        C19981l.m26525g(itfes, "itfes");
        StringVector stringVector = new StringVector(itfes.size());
        try {
            int i10 = 0;
            for (Object obj : itfes) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                stringVector.put(i10, (String) obj);
                i10 = i11;
            }
            Expected<Unit> expected = this.provider.disableITFEs(stringVector).toExpected();
            stringVector.close();
            return expected;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(stringVector, th2);
                throw th3;
            }
        }
    }

    public final Expected<Unit> enableITFE(String itfe) {
        C19981l.m26525g(itfe, "itfe");
        return this.provider.enableITFE(itfe).toExpected();
    }

    public final Expected<Unit> enableITFEs(List<String> itfes) throws Exception {
        C19981l.m26525g(itfes, "itfes");
        StringVector stringVector = new StringVector(itfes.size());
        try {
            int i10 = 0;
            for (Object obj : itfes) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                stringVector.put(i10, (String) obj);
                i10 = i11;
            }
            Expected<Unit> expected = this.provider.enableITFEs(stringVector).toExpected();
            stringVector.close();
            return expected;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(stringVector, th2);
                throw th3;
            }
        }
    }

    public final Expected<List<String>> getITFEs() {
        return ExpectedKt.map(this.provider.getITFEs().toExpected(), new C0844a(0));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ITFEProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        com.apple.mediaservices.amskit.bindings.ITFEProvider itfeProvider$AMSKit_fullRelease = amsKit.getItfeProvider$AMSKit_fullRelease();
        C19981l.m26524f(itfeProvider$AMSKit_fullRelease, "<get-itfeProvider>(...)");
        this(itfeProvider$AMSKit_fullRelease);
    }
}
