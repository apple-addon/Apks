package lk;

import com.apple.android.music.playback.BR;
import jk.A;
import jk.D;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f64556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f64557b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:24:0x0033  */
        public static boolean a(A request, D d10) {
            l.g(request, "request");
            int i10 = d10.f61296d;
            if (i10 != 200 && i10 != 410 && i10 != 414 && i10 != 501 && i10 != 203 && i10 != 204) {
                if (i10 == 307) {
                    if (D.b("Expires", d10) == null && d10.a().f61363c == -1 && !d10.a().f61366f && !d10.a().f61365e) {
                        return false;
                    }
                } else if (i10 != 308 && i10 != 404 && i10 != 405) {
                    switch (i10) {
                        case BR.negativeOptionDrawable /* 300 */:
                        case BR.networkBadgeUrl /* 301 */:
                            break;
                        case BR.networkBadgeVisible /* 302 */:
                            if (D.b("Expires", d10) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (d10.a().f61362b || request.a().f61362b) ? false : true;
        }
    }

    public c(A a10, D d10) {
        this.f64556a = a10;
        this.f64557b = d10;
    }
}
