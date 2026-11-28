package jk;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import wk.C6716f;
import wk.InterfaceC6717g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f61437c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f61438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f61439b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f61440a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f61441b = new ArrayList();
    }

    static {
        Pattern pattern = w.f61470e;
        f61437c = w.a.a(AppleHeaderName.ContentTypeForm);
    }

    public q(ArrayList encodedNames, ArrayList encodedValues) {
        kotlin.jvm.internal.l.g(encodedNames, "encodedNames");
        kotlin.jvm.internal.l.g(encodedValues, "encodedValues");
        this.f61438a = kk.b.x(encodedNames);
        this.f61439b = kk.b.x(encodedValues);
    }

    @Override // jk.C
    public final long a() {
        return d(null, true);
    }

    @Override // jk.C
    public final w b() {
        return f61437c;
    }

    @Override // jk.C
    public final void c(InterfaceC6717g interfaceC6717g) throws IOException {
        d(interfaceC6717g, false);
    }

    public final long d(InterfaceC6717g interfaceC6717g, boolean z10) throws EOFException {
        C6716f c6716fG;
        if (z10) {
            c6716fG = new C6716f();
        } else {
            kotlin.jvm.internal.l.d(interfaceC6717g);
            c6716fG = interfaceC6717g.g();
        }
        List<String> list = this.f61438a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                c6716fG.o0(38);
            }
            c6716fG.M0(list.get(i10));
            c6716fG.o0(61);
            c6716fG.M0(this.f61439b.get(i10));
        }
        if (!z10) {
            return 0L;
        }
        long j10 = c6716fG.f82414b;
        c6716fG.a();
        return j10;
    }
}
