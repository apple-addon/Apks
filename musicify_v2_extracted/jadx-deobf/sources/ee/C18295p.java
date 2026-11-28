package ee;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import be.C10005o;
import de.C18127h;
import ge.C18732b;
import java.util.Objects;
import p582ce.C10317j;

/* JADX INFO: renamed from: ee.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18295p extends MediaSessionCompat.AbstractC8575a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18297r f58807e;

    public C18295p(C18297r c18297r) {
        Objects.requireNonNull(c18297r);
        this.f58807e = c18297r;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: a */
    public final void mo11113a(String str) {
        byte b10;
        C18297r.f58809v.m24856a("onCustomAction with action = %s", str);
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
        C18297r c18297r = this.f58807e;
        if (b10 == 0) {
            long j10 = c18297r.f58814e.f58320c;
            C18127h c18127h = c18297r.f58823n;
            if (c18127h == null) {
                return;
            }
            long jMin = Math.min(c18127h.m24134i(), Math.max(0L, c18127h.m24127b() + j10));
            C18127h c18127h2 = c18297r.f58823n;
            if (c18127h2 == null) {
                return;
            }
            c18127h2.m24146u(new C10005o(jMin));
            return;
        }
        if (b10 == 1) {
            long j11 = -c18297r.f58814e.f58320c;
            C18127h c18127h3 = c18297r.f58823n;
            if (c18127h3 == null) {
                return;
            }
            long jMin2 = Math.min(c18127h3.m24134i(), Math.max(0L, c18127h3.m24127b() + j11));
            C18127h c18127h4 = c18297r.f58823n;
            if (c18127h4 == null) {
                return;
            }
            c18127h4.m24146u(new C10005o(jMin2));
            return;
        }
        if (b10 == 2) {
            C10317j c10317j = c18297r.f58813d;
            if (c10317j != null) {
                c10317j.m14803b(true);
                return;
            }
            return;
        }
        if (b10 == 3) {
            C10317j c10317j2 = c18297r.f58813d;
            if (c10317j2 != null) {
                c10317j2.m14803b(false);
                return;
            }
            return;
        }
        Intent intent = new Intent(str);
        intent.setComponent(c18297r.f58816g);
        int i10 = Build.VERSION.SDK_INT;
        Context context = c18297r.f58810a;
        if (i10 < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: b */
    public final boolean mo11114b(Intent intent) {
        C18127h c18127h;
        C18297r.f58809v.m24856a("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            return true;
        }
        if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (c18127h = this.f58807e.f58823n) == null) {
            return true;
        }
        c18127h.m24147v();
        return true;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: c */
    public final void mo11115c() {
        C18297r.f58809v.m24856a("onPause", new Object[0]);
        C18127h c18127h = this.f58807e.f58823n;
        if (c18127h != null) {
            c18127h.m24147v();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: d */
    public final void mo11116d() {
        C18297r.f58809v.m24856a("onPlay", new Object[0]);
        C18127h c18127h = this.f58807e.f58823n;
        if (c18127h != null) {
            c18127h.m24147v();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: e */
    public final void mo11117e(long j10) {
        C18732b c18732b = C18297r.f58809v;
        C18297r.f58809v.m24856a("onSeekTo %d", Long.valueOf(j10));
        C18127h c18127h = this.f58807e.f58823n;
        if (c18127h == null) {
            return;
        }
        c18127h.m24146u(new C10005o(j10));
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: f */
    public final void mo11118f() {
        C18297r.f58809v.m24856a("onSkipToNext", new Object[0]);
        C18127h c18127h = this.f58807e.f58823n;
        if (c18127h != null) {
            c18127h.m24143r();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC8575a
    /* JADX INFO: renamed from: g */
    public final void mo11119g() {
        C18297r.f58809v.m24856a("onSkipToPrevious", new Object[0]);
        C18127h c18127h = this.f58807e.f58823n;
        if (c18127h != null) {
            c18127h.m24144s();
        }
    }
}
