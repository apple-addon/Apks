package p104ee;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import java.util.Objects;
import p038be.C3126o;
import p060ce.C3210j;
import p082de.C4929h;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends MediaSessionCompat.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f57288e;

    public p(r rVar) {
        Objects.requireNonNull(rVar);
        this.f57288e = rVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void a(String str) {
        byte b10;
        r.f57290v.a("onCustomAction with action = %s", str);
        switch (str) {
            case "com.google.android.gms.cast.framework.action.REWIND":
                b10 = 1;
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                b10 = 2;
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                b10 = 3;
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                b10 = 0;
                break;
            default:
                b10 = -1;
                break;
        }
        r rVar = this.f57288e;
        if (b10 == 0) {
            long j10 = rVar.f57295e.f56813c;
            C4929h c4929h = rVar.f57303n;
            if (c4929h == null) {
                return;
            }
            long jMin = Math.min(c4929h.i(), Math.max(0L, c4929h.b() + j10));
            C4929h c4929h2 = rVar.f57303n;
            if (c4929h2 == null) {
                return;
            }
            c4929h2.u(new C3126o(jMin));
            return;
        }
        if (b10 == 1) {
            long j11 = -rVar.f57295e.f56813c;
            C4929h c4929h3 = rVar.f57303n;
            if (c4929h3 == null) {
                return;
            }
            long jMin2 = Math.min(c4929h3.i(), Math.max(0L, c4929h3.b() + j11));
            C4929h c4929h4 = rVar.f57303n;
            if (c4929h4 == null) {
                return;
            }
            c4929h4.u(new C3126o(jMin2));
            return;
        }
        if (b10 == 2) {
            C3210j c3210j = rVar.f57294d;
            if (c3210j != null) {
                c3210j.b(true);
                return;
            }
            return;
        }
        if (b10 == 3) {
            C3210j c3210j2 = rVar.f57294d;
            if (c3210j2 != null) {
                c3210j2.b(false);
                return;
            }
            return;
        }
        Intent intent = new Intent(str);
        intent.setComponent(rVar.f57297g);
        int i10 = Build.VERSION.SDK_INT;
        Context context = rVar.f57291a;
        if (i10 < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final boolean b(Intent intent) {
        C4929h c4929h;
        r.f57290v.a("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            return true;
        }
        if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (c4929h = this.f57288e.f57303n) == null) {
            return true;
        }
        c4929h.v();
        return true;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void c() {
        r.f57290v.a("onPause", new Object[0]);
        C4929h c4929h = this.f57288e.f57303n;
        if (c4929h != null) {
            c4929h.v();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void d() {
        r.f57290v.a("onPlay", new Object[0]);
        C4929h c4929h = this.f57288e.f57303n;
        if (c4929h != null) {
            c4929h.v();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void e(long j10) {
        C4993b c4993b = r.f57290v;
        r.f57290v.a("onSeekTo %d", Long.valueOf(j10));
        C4929h c4929h = this.f57288e.f57303n;
        if (c4929h == null) {
            return;
        }
        c4929h.u(new C3126o(j10));
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void f() {
        r.f57290v.a("onSkipToNext", new Object[0]);
        C4929h c4929h = this.f57288e.f57303n;
        if (c4929h != null) {
            c4929h.r();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void g() {
        r.f57290v.a("onSkipToPrevious", new Object[0]);
        C4929h c4929h = this.f57288e.f57303n;
        if (c4929h != null) {
            c4929h.s();
        }
    }
}
