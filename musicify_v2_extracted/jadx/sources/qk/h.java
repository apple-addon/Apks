package qk;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f74572f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, f fVar, r rVar) {
        super(str, true);
        this.f74571e = fVar;
        this.f74572f = rVar;
    }

    @Override // mk.a
    public final long a() {
        try {
            this.f74571e.f74540a.b(this.f74572f);
            return -1L;
        } catch (IOException e10) {
            sk.h hVar = sk.h.f75819a;
            sk.h hVar2 = sk.h.f75819a;
            String str = "Http2Connection.Listener failure for " + this.f74571e.f74543c;
            hVar2.getClass();
            sk.h.g(4, str, e10);
            try {
                this.f74572f.c(b.PROTOCOL_ERROR, e10);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
