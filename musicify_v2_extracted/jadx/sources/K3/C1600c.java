package K3;

import C3.C1004w;
import C3.d0;
import J4.C1416j1;
import Uf.l0;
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
import com.apple.android.music.playback.BR;
import p509z3.C7043f;

/* JADX INFO: renamed from: K3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1600c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1416j1 f10327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f10328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f10329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0086c f10330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f10331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public W3.j f10332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1598a f10333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AudioDeviceInfo f10334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C7043f f10335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10336k;

    /* JADX INFO: renamed from: K3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AudioDeviceCallback {
        public a() {
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C1600c.this.c();
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            C1600c c1600c = C1600c.this;
            if (d0.m(audioDeviceInfoArr, c1600c.f10334i)) {
                c1600c.f10334i = null;
            }
            c1600c.c();
        }
    }

    /* JADX INFO: renamed from: K3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f10338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f10339b;

        public b(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f10338a = contentResolver;
            this.f10339b = uri;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            C1600c.this.c();
        }
    }

    /* JADX INFO: renamed from: K3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0086c extends BroadcastReceiver {
        public C0086c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C1600c c1600c = C1600c.this;
            c1600c.b(C1598a.b(context, intent, c1600c.f10335j, c1600c.f10334i, c1600c.a()));
        }
    }

    public C1600c(Context context, C1416j1 c1416j1, C7043f c7043f, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f10326a = applicationContext;
        this.f10327b = c1416j1;
        this.f10335j = c7043f;
        this.f10334i = audioDeviceInfo;
        int i10 = d0.f1720a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.f10328c = handler;
        this.f10329d = new a();
        this.f10330e = new C0086c();
        l0 l0Var = C1598a.f10312e;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f10331f = uriFor != null ? new b(handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final l0 a() {
        W3.j jVar;
        Spatializer spatializer;
        if (Build.VERSION.SDK_INT < 32 || (jVar = this.f10332g) == null) {
            Uf.E.b bVar = Uf.E.f22670b;
            return l0.f22820e;
        }
        Spatializer spatializer2 = jVar.f24737a;
        if (spatializer2 != null && jVar.f24738b && spatializer2.isAvailable() && (spatializer = jVar.f24737a) != null && spatializer.isEnabled()) {
            return Uf.E.E(Integer.valueOf(BR.isSelectAllChecked));
        }
        Uf.E.b bVar2 = Uf.E.f22670b;
        return l0.f22820e;
    }

    public final void b(C1598a c1598a) {
        if (!this.f10336k || c1598a.equals(this.f10333h)) {
            return;
        }
        this.f10333h = c1598a;
        E e10 = (E) this.f10327b.f8643a;
        e10.g();
        C1598a c1598a2 = e10.f10146h;
        if (c1598a2 == null || c1598a.equals(c1598a2)) {
            return;
        }
        e10.f10146h = c1598a;
        C1004w<InterfaceC1606i.e> c1004w = e10.f10144f;
        if (c1004w != null) {
            c1004w.f(-1, new J3.G(2));
        }
    }

    public final void c() {
        l0 l0VarA = a();
        C7043f c7043f = this.f10335j;
        AudioDeviceInfo audioDeviceInfo = this.f10334i;
        l0 l0Var = C1598a.f10312e;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.f10326a;
        b(C1598a.b(context, context.registerReceiver(null, intentFilter), c7043f, audioDeviceInfo, l0VarA));
    }
}
