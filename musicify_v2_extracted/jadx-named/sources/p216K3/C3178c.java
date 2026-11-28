package p216K3;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.apple.android.music.playback.C13449BR;
import p047C3.C0519d0;
import p047C3.C0549w;
import p195J3.C2456G;
import p196J4.C2724j1;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p461W3.C7407j;
import p987z3.C25727f;

/* JADX INFO: renamed from: K3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3178c {

    /* JADX INFO: renamed from: a */
    public final Context f10445a;

    /* JADX INFO: renamed from: b */
    public final C2724j1 f10446b;

    /* JADX INFO: renamed from: c */
    public final Handler f10447c;

    /* JADX INFO: renamed from: d */
    public final a f10448d;

    /* JADX INFO: renamed from: e */
    public final c f10449e;

    /* JADX INFO: renamed from: f */
    public final b f10450f;

    /* JADX INFO: renamed from: g */
    public C7407j f10451g;

    /* JADX INFO: renamed from: h */
    public C3176a f10452h;

    /* JADX INFO: renamed from: i */
    public AudioDeviceInfo f10453i;

    /* JADX INFO: renamed from: j */
    public C25727f f10454j;

    /* JADX INFO: renamed from: k */
    public boolean f10455k;

    /* JADX INFO: renamed from: K3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AudioDeviceCallback {
        public a() {
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C3178c.this.m5024c();
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            C3178c c3178c = C3178c.this;
            if (C0519d0.m999m(audioDeviceInfoArr, c3178c.f10453i)) {
                c3178c.f10453i = null;
            }
            c3178c.m5024c();
        }
    }

    /* JADX INFO: renamed from: K3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends ContentObserver {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f10457a;

        /* JADX INFO: renamed from: b */
        public final Uri f10458b;

        public b(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f10457a = contentResolver;
            this.f10458b = uri;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            C3178c.this.m5024c();
        }
    }

    /* JADX INFO: renamed from: K3.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C3178c c3178c = C3178c.this;
            c3178c.m5023b(C3176a.m5020b(context, intent, c3178c.f10454j, c3178c.f10453i, c3178c.m5022a()));
        }
    }

    public C3178c(Context context, C2724j1 c2724j1, C25727f c25727f, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f10445a = applicationContext;
        this.f10446b = c2724j1;
        this.f10454j = c25727f;
        this.f10453i = audioDeviceInfo;
        int i10 = C0519d0.f1713a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.f10447c = handler;
        this.f10448d = new a();
        this.f10449e = new c();
        C6809l0 c6809l0 = C3176a.f10431e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f10450f = uriFor != null ? new b(handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    /* JADX INFO: renamed from: a */
    public final C6809l0 m5022a() {
        C7407j c7407j;
        Spatializer spatializer;
        if (Build.VERSION.SDK_INT < 32 || (c7407j = this.f10451g) == null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        Spatializer spatializer2 = c7407j.f25062a;
        if (spatializer2 != null && c7407j.f25063b && spatializer2.isAvailable() && (spatializer = c7407j.f25062a) != null && spatializer.isEnabled()) {
            return AbstractC6765E.m9119E(Integer.valueOf(C13449BR.isSelectAllChecked));
        }
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    /* JADX INFO: renamed from: b */
    public final void m5023b(C3176a c3176a) {
        if (!this.f10455k || c3176a.equals(this.f10452h)) {
            return;
        }
        this.f10452h = c3176a;
        C3157E c3157e = (C3157E) this.f10446b.f8742a;
        c3157e.m4943g();
        C3176a c3176a2 = c3157e.f10259h;
        if (c3176a2 == null || c3176a.equals(c3176a2)) {
            return;
        }
        c3157e.f10259h = c3176a;
        C0549w<InterfaceC3184i.e> c0549w = c3157e.f10257f;
        if (c0549w != null) {
            c0549w.m1055f(-1, new C2456G(2));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5024c() {
        C6809l0 c6809l0M5022a = m5022a();
        C25727f c25727f = this.f10454j;
        AudioDeviceInfo audioDeviceInfo = this.f10453i;
        C6809l0 c6809l0 = C3176a.f10431e;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.f10445a;
        m5023b(C3176a.m5020b(context, context.registerReceiver(null, intentFilter), c25727f, audioDeviceInfo, c6809l0M5022a));
    }
}
