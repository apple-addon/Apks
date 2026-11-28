package p196J4;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0524g;
import p112F3.C1255m;
import p118F9.C1361g;
import p145Gf.RunnableC1672A;
import p216K3.ExecutorC3153A;
import p413Tf.C6477s;
import p413Tf.InterfaceC6476r;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p512Yf.C7991a;
import p533Zf.C8293m;
import p533Zf.InterfaceC8292l;
import p533Zf.InterfaceFutureC8297q;
import p725k2.C19650j;
import p725k2.C19653m;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2758p implements C2683c2.a {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC6476r<Integer> f9014h = C6477s.m8705a(new C2752o());

    /* JADX INFO: renamed from: a */
    public final Context f9015a;

    /* JADX INFO: renamed from: b */
    public final int f9016b;

    /* JADX INFO: renamed from: c */
    public final NotificationManager f9017c;

    /* JADX INFO: renamed from: d */
    public b f9018d;

    /* JADX INFO: renamed from: e */
    public final int f9019e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0524g f9020f;

    /* JADX INFO: renamed from: g */
    public C2692e f9021g;

    /* JADX INFO: renamed from: J4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f9022a;

        /* JADX INFO: renamed from: b */
        public final C1361g f9023b = new C1361g(8);

        /* JADX INFO: renamed from: c */
        public final int f9024c;

        /* JADX INFO: renamed from: d */
        public boolean f9025d;

        public a(Context context) {
            this.f9022a = context;
            InterfaceC6476r<Integer> interfaceC6476r = C2758p.f9014h;
            this.f9024c = R.string.default_notification_channel_name;
        }
    }

    /* JADX INFO: renamed from: J4.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC8292l<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final C19653m f9026a;

        /* JADX INFO: renamed from: b */
        public final C2725j2 f9027b;

        /* JADX INFO: renamed from: c */
        public boolean f9028c;

        public b(C19653m c19653m, C2725j2 c2725j2) {
            this.f9026a = c19653m;
            this.f9027b = c2725j2;
        }

        @Override // p533Zf.InterfaceC8292l
        /* JADX INFO: renamed from: a */
        public final void mo4236a(Throwable th2) {
            if (this.f9028c) {
                return;
            }
            C0550x.m1062g("Failed to load bitmap: " + th2.getMessage());
        }

        @Override // p533Zf.InterfaceC8292l
        public final void onSuccess(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (this.f9028c) {
                return;
            }
            C19653m c19653m = this.f9026a;
            c19653m.m26229e(bitmap2);
            final C2683c2 c2683c2 = new C2683c2(c19653m.m26226a());
            C2725j2 c2725j2 = this.f9027b;
            final C2755o2 c2755o2 = c2725j2.f8743a;
            final int i10 = c2725j2.f8744b;
            final C2767q2 c2767q2 = c2725j2.f8745c;
            c2755o2.f8990e.execute(new Runnable() { // from class: J4.m2
                @Override // java.lang.Runnable
                public final void run() {
                    C2767q2 c2767q3 = c2767q2;
                    C2683c2 c2683c3 = c2683c2;
                    C2755o2 c2755o3 = c2755o2;
                    if (i10 == c2755o3.f8995k) {
                        try {
                            c2755o3.m4559f(c2767q3, c2683c3, c2755o3.m4557d(false));
                        } catch (IllegalStateException e10) {
                            if (Build.VERSION.SDK_INT < 31 || !C2689d2.m4321a(e10)) {
                                throw e10;
                            }
                            AbstractServiceC2732k3 abstractServiceC2732k3 = c2755o3.f8986a;
                            abstractServiceC2732k3.f8774c.post(new RunnableC1672A(abstractServiceC2732k3, 2));
                        }
                    }
                }
            });
        }
    }

    public C2758p(a aVar) {
        C1361g c1361g = aVar.f9023b;
        Context context = aVar.f9022a;
        this.f9015a = context;
        this.f9016b = aVar.f9024c;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        this.f9017c = notificationManager;
        this.f9019e = R.drawable.media3_notification_small_icon;
    }

    /* JADX INFO: renamed from: a */
    public final C2683c2 m4563a(C2767q2 c2767q2, AbstractC6765E abstractC6765E, C2746n c2746n, C2725j2 c2725j2) {
        int i10;
        String str;
        C2758p c2758p;
        C19653m c19653m;
        boolean z10;
        int i11 = 1;
        Context context = this.f9015a;
        String string = context.getString(this.f9016b);
        int i12 = C0519d0.f1713a;
        NotificationManager notificationManager = this.f9017c;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("default_channel_id", string, 2));
        }
        InterfaceC25705F interfaceC25705FM4590c = c2767q2.m4590c();
        C19653m c19653m2 = new C19653m(context, "default_channel_id");
        ArrayList<C19650j> arrayList = c19653m2.f63388b;
        Notification notification = c19653m2.f63409w;
        C2727j4 c2727j4 = new C2727j4(c2767q2);
        InterfaceC25705F.a aVarMo4081L = interfaceC25705FM4590c.mo4081L();
        C2572G2 c2572g2 = c2767q2.f9044a;
        boolean zM979X = C0519d0.m979X(interfaceC25705FM4590c, c2572g2.f8183p);
        C6809l0 c6809l0M4362j = C2698f.m4362j(abstractC6765E, true, true, 9);
        boolean zM4358c = C2698f.m4358c(2, c6809l0M4362j);
        boolean zM4358c2 = C2698f.m4358c(3, c6809l0M4362j);
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        if (zM4358c) {
            aVar.m9111c((C2698f) c6809l0M4362j.get(0));
            i10 = 1;
        } else {
            if (aVarMo4081L.f88377a.m32148a(7, 6)) {
                C2698f.a aVar2 = new C2698f.a(57413);
                aVar2.m4375c(6);
                aVar2.f8656f = context.getString(R.string.media3_controls_seek_to_previous_description);
                aVar.m9111c(aVar2.m4373a());
            }
            i11 = 0;
            i10 = 1;
        }
        if (aVarMo4081L.m32077a(i10)) {
            if (zM979X) {
                C2698f.a aVar3 = new C2698f.a(57399);
                aVar3.m4375c(1);
                aVar3.f8656f = context.getString(R.string.media3_controls_play_description);
                aVar.m9111c(aVar3.m4373a());
            } else {
                C2698f.a aVar4 = new C2698f.a(57396);
                aVar4.m4375c(i10);
                aVar4.f8656f = context.getString(R.string.media3_controls_pause_description);
                aVar.m9111c(aVar4.m4373a());
            }
        }
        if (zM4358c2) {
            aVar.m9111c((C2698f) c6809l0M4362j.get(i11));
            i11++;
        } else if (aVarMo4081L.f88377a.m32148a(9, 8)) {
            C2698f.a aVar5 = new C2698f.a(57412);
            aVar5.m4375c(8);
            aVar5.f8656f = context.getString(R.string.media3_controls_seek_to_next_description);
            aVar.m9111c(aVar5.m4373a());
        }
        while (i11 < c6809l0M4362j.f23114d) {
            aVar.m9111c((C2698f) c6809l0M4362j.get(i11));
            i11++;
        }
        C6809l0 c6809l0M9128g = aVar.m9128g();
        int[] iArrCopyOf = new int[3];
        int[] iArr = new int[3];
        Arrays.fill(iArrCopyOf, -1);
        Arrays.fill(iArr, -1);
        boolean z11 = false;
        int i13 = 0;
        while (true) {
            int i14 = c6809l0M9128g.f23114d;
            str = c2572g2.f8176i;
            if (i13 >= i14) {
                break;
            }
            C2698f c2698f = (C2698f) c6809l0M9128g.get(i13);
            C6809l0 c6809l0 = c6809l0M9128g;
            C2775r4 c2775r4 = c2698f.f8641a;
            int[] iArr2 = iArr;
            CharSequence charSequence = c2698f.f8646f;
            boolean z12 = z11;
            int i15 = c2698f.f8644d;
            if (c2775r4 != null) {
                c2746n.getClass();
                int i16 = c2775r4.f9097a;
                C1255m.m2200n(i16 == 0);
                AbstractServiceC2732k3 abstractServiceC2732k3 = (AbstractServiceC2732k3) c2746n.f8931a;
                IconCompat iconCompatM11639b = IconCompat.m11639b(abstractServiceC2732k3, i15);
                Class<?> cls = abstractServiceC2732k3.getClass();
                C1255m.m2200n(i16 == 0);
                int iNextInt = ThreadLocalRandom.current().nextInt();
                C1255m.m2200n(i16 == 0);
                Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                intent.setData(C2572G2.m4209d(str));
                intent.setComponent(new ComponentName(abstractServiceC2732k3, cls));
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", c2775r4.f9098b);
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", c2775r4.f9099c);
                arrayList.add(new C19650j(iconCompatM11639b, charSequence, PendingIntent.getService(abstractServiceC2732k3, iNextInt, intent, 201326592)));
            } else {
                int i17 = c2698f.f8642b;
                C1255m.m2211y(i17 != -1);
                IconCompat iconCompatM11639b2 = IconCompat.m11639b(context, i15);
                AbstractServiceC2732k3 abstractServiceC2732k4 = (AbstractServiceC2732k3) c2746n.f8931a;
                Class<?> cls2 = abstractServiceC2732k4.getClass();
                int iM4496c = C2739l4.m4496c(i17);
                C1255m.m2200n(C2739l4.m4495b(iM4496c));
                Bundle bundle = Bundle.EMPTY;
                boolean playWhenReady = c2767q2.m4590c().getPlayWhenReady();
                String str2 = c2572g2.f8176i;
                arrayList.add(new C19650j(iconCompatM11639b2, charSequence, (playWhenReady || i17 != 1) ? PendingIntent.getService(abstractServiceC2732k4, iM4496c, C2739l4.m4494a(abstractServiceC2732k4, iM4496c, bundle, str2, cls2), 201326592) : PendingIntent.getForegroundService(abstractServiceC2732k4, iM4496c, C2739l4.m4494a(abstractServiceC2732k4, iM4496c, bundle, str2, cls2), 201326592)));
            }
            int i18 = c2698f.f8647g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            if (i18 < 0 || i18 >= 3) {
                C7991a c7991a = c2698f.f8648h;
                if (c7991a.m10447a(0) == 2) {
                    iArr2[0] = i13;
                } else if (c7991a.m10447a(0) == 1) {
                    iArr2[1] = i13;
                } else if (c7991a.m10447a(0) == 3) {
                    iArr2[2] = i13;
                }
                z10 = z12;
            } else {
                iArrCopyOf[i18] = i13;
                z10 = true;
            }
            i13++;
            z11 = z10;
            c6809l0M9128g = c6809l0;
            iArr = iArr2;
            c19653m2 = c19653m2;
            notification = notification;
            interfaceC25705FM4590c = interfaceC25705FM4590c;
            context = context;
        }
        InterfaceC25705F interfaceC25705F = interfaceC25705FM4590c;
        C19653m c19653m3 = c19653m2;
        Notification notification2 = notification;
        int[] iArr3 = iArr;
        if (!z11) {
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 3; i20 < i21; i21 = 3) {
                int i22 = iArr3[i20];
                if (i22 != -1) {
                    iArrCopyOf[i19] = i22;
                    i19++;
                }
                i20++;
            }
        }
        for (int i23 = 0; i23 < 3; i23++) {
            if (iArrCopyOf[i23] == -1) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i23);
                break;
            }
        }
        c2727j4.f8749c = iArrCopyOf;
        if (interfaceC25705F.mo4110h(18)) {
            C25746y c25746yMo4113i0 = interfaceC25705F.mo4113i0();
            c19653m = c19653m3;
            c19653m.f63391e = C19653m.m26225b(c25746yMo4113i0.f89110a);
            c19653m.m26227c(c25746yMo4113i0.f89111b);
            c2758p = this;
            C2692e c2692e = c2758p.f9021g;
            InterfaceC0524g interfaceC0524g = c2572g2.f8180m;
            if (c2692e == null || !interfaceC0524g.equals(c2758p.f9020f)) {
                c2758p.f9020f = interfaceC0524g;
                c2758p.f9021g = new C2692e(new C2823z4(interfaceC0524g, f9014h.get().intValue()));
            }
            InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1016a = c2758p.f9021g.mo1016a(c25746yMo4113i0);
            if (interfaceFutureC8297qMo1016a != null) {
                b bVar = c2758p.f9018d;
                if (bVar != null) {
                    bVar.f9028c = true;
                }
                if (interfaceFutureC8297qMo1016a.isDone()) {
                    try {
                        c19653m.m26229e((Bitmap) C8293m.m10848i1(interfaceFutureC8297qMo1016a));
                    } catch (CancellationException | ExecutionException e10) {
                        C0550x.m1062g("Failed to load bitmap: " + e10.getMessage());
                    }
                } else {
                    b bVar2 = new b(c19653m, c2725j2);
                    c2758p.f9018d = bVar2;
                    Handler handler = c2767q2.mo4060b().f8179l;
                    Objects.requireNonNull(handler);
                    interfaceFutureC8297qMo1016a.mo8594o(new C8293m.a(interfaceFutureC8297qMo1016a, bVar2), new ExecutorC3153A(handler));
                }
            }
        } else {
            c2758p = this;
            c19653m = c19653m3;
        }
        long jCurrentTimeMillis = (!interfaceC25705F.isPlaying() || interfaceC25705F.isPlayingAd() || interfaceC25705F.mo4112i() || interfaceC25705F.getPlaybackParameters().f88372a != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - interfaceC25705F.getContentPosition();
        boolean z13 = jCurrentTimeMillis != C16311C.TIME_UNSET;
        if (!z13) {
            jCurrentTimeMillis = 0;
        }
        notification2.when = jCurrentTimeMillis;
        c19653m.f63397k = z13;
        c19653m.f63398l = z13;
        if (Build.VERSION.SDK_INT >= 31) {
            c19653m.f63407u = 1;
        }
        c19653m.f63393g = c2572g2.f8188u;
        c2746n.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true);
        AbstractServiceC2732k3 abstractServiceC2732k5 = (AbstractServiceC2732k3) c2746n.f8931a;
        Class<?> cls3 = abstractServiceC2732k5.getClass();
        C1255m.m2200n(C2739l4.m4495b(86));
        Bundle bundle3 = Bundle.EMPTY;
        notification2.deleteIntent = PendingIntent.getService(abstractServiceC2732k5, 86, C2739l4.m4494a(abstractServiceC2732k5, 86, bundle2, str, cls3), 201326592);
        c19653m.m26228d(8, true);
        notification2.icon = c2758p.f9019e;
        c19653m.m26230f(c2727j4);
        c19653m.f63405s = 1;
        c19653m.m26228d(2, false);
        c19653m.f63400n = "media3_group_key";
        return new C2683c2(c19653m.m26226a());
    }
}
