package lk;

import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p721jk.C19572A;
import p721jk.C19575D;

/* JADX INFO: renamed from: lk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20413c {

    /* JADX INFO: renamed from: a */
    public final C19572A f66202a;

    /* JADX INFO: renamed from: b */
    public final C19575D f66203b;

    /* JADX INFO: renamed from: lk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:24:0x0033  */
        /* JADX INFO: renamed from: a */
        public static boolean m26911a(C19572A request, C19575D c19575d) {
            C19981l.m26525g(request, "request");
            int i10 = c19575d.f62885d;
            if (i10 != 200 && i10 != 410 && i10 != 414 && i10 != 501 && i10 != 203 && i10 != 204) {
                if (i10 == 307) {
                    if (C19575D.m25973b("Expires", c19575d) == null && c19575d.m25974a().f62955c == -1 && !c19575d.m25974a().f62958f && !c19575d.m25974a().f62957e) {
                        return false;
                    }
                } else if (i10 != 308 && i10 != 404 && i10 != 405) {
                    switch (i10) {
                        case C13449BR.negativeOptionDrawable /* 300 */:
                        case C13449BR.networkBadgeUrl /* 301 */:
                            break;
                        case C13449BR.networkBadgeVisible /* 302 */:
                            if (C19575D.m25973b("Expires", c19575d) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (c19575d.m25974a().f62954b || request.m25961a().f62954b) ? false : true;
        }
    }

    public C20413c(C19572A c19572a, C19575D c19575d) {
        this.f66202a = c19572a;
        this.f66203b = c19575d;
    }
}
