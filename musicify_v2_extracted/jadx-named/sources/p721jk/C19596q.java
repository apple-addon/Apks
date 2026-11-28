package p721jk;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p739kk.C19958b;
import p939wk.C24742f;
import p939wk.InterfaceC24743g;

/* JADX INFO: renamed from: jk.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19596q extends AbstractC19574C {

    /* JADX INFO: renamed from: c */
    public static final C19602w f63032c;

    /* JADX INFO: renamed from: a */
    public final List<String> f63033a;

    /* JADX INFO: renamed from: b */
    public final List<String> f63034b;

    /* JADX INFO: renamed from: jk.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f63035a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final ArrayList f63036b = new ArrayList();
    }

    static {
        Pattern pattern = C19602w.f63065e;
        f63032c = C19602w.a.m26062a(AppleHeaderName.ContentTypeForm);
    }

    public C19596q(ArrayList encodedNames, ArrayList encodedValues) {
        C19981l.m26525g(encodedNames, "encodedNames");
        C19981l.m26525g(encodedValues, "encodedValues");
        this.f63033a = C19958b.m26482x(encodedNames);
        this.f63034b = C19958b.m26482x(encodedValues);
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: a */
    public final long mo345a() {
        return m26019d(null, true);
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: b */
    public final C19602w mo346b() {
        return f63032c;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: c */
    public final void mo347c(InterfaceC24743g interfaceC24743g) throws IOException {
        m26019d(interfaceC24743g, false);
    }

    /* JADX INFO: renamed from: d */
    public final long m26019d(InterfaceC24743g interfaceC24743g, boolean z10) throws EOFException {
        C24742f c24742fMo30726g;
        if (z10) {
            c24742fMo30726g = new C24742f();
        } else {
            C19981l.m26522d(interfaceC24743g);
            c24742fMo30726g = interfaceC24743g.mo30726g();
        }
        List<String> list = this.f63033a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                c24742fMo30726g.m30804o0(38);
            }
            c24742fMo30726g.m30787M0(list.get(i10));
            c24742fMo30726g.m30804o0(61);
            c24742fMo30726g.m30787M0(this.f63034b.get(i10));
        }
        if (!z10) {
            return 0L;
        }
        long j10 = c24742fMo30726g.f84259b;
        c24742fMo30726g.m30790a();
        return j10;
    }
}
