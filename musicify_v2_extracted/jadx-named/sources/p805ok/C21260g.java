package p805ok;

import java.util.regex.Pattern;
import p721jk.AbstractC19577F;
import p721jk.C19602w;
import p939wk.C24728C;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: ok.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21260g extends AbstractC19577F {

    /* JADX INFO: renamed from: a */
    public final String f69121a;

    /* JADX INFO: renamed from: b */
    public final long f69122b;

    /* JADX INFO: renamed from: c */
    public final C24728C f69123c;

    public C21260g(String str, long j10, C24728C c24728c) {
        this.f69121a = str;
        this.f69122b = j10;
        this.f69123c = c24728c;
    }

    @Override // p721jk.AbstractC19577F
    /* JADX INFO: renamed from: b */
    public final long mo392b() {
        return this.f69122b;
    }

    @Override // p721jk.AbstractC19577F
    /* JADX INFO: renamed from: c */
    public final C19602w mo393c() {
        String str = this.f69121a;
        if (str == null) {
            return null;
        }
        Pattern pattern = C19602w.f63065e;
        return C19602w.a.m26063b(str);
    }

    @Override // p721jk.AbstractC19577F
    /* JADX INFO: renamed from: h */
    public final InterfaceC24744h mo394h() {
        return this.f69123c;
    }
}
