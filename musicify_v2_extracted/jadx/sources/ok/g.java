package ok;

import java.util.regex.Pattern;
import jk.F;
import jk.w;
import wk.C;
import wk.InterfaceC6718h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f67445c;

    public g(String str, long j10, C c10) {
        this.f67443a = str;
        this.f67444b = j10;
        this.f67445c = c10;
    }

    @Override // jk.F
    public final long b() {
        return this.f67444b;
    }

    @Override // jk.F
    public final w c() {
        String str = this.f67443a;
        if (str == null) {
            return null;
        }
        Pattern pattern = w.f61470e;
        return w.a.b(str);
    }

    @Override // jk.F
    public final InterfaceC6718h h() {
        return this.f67445c;
    }
}
