package p253M0;

import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.music.R;
import com.google.android.gms.internal.play_billing.C17307C;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p093E5.C1000b;
import p108F.C1177D;
import p452Ve.InterfaceC7197g;
import p452Ve.InterfaceC7198h;
import p620ea.InterfaceC18264d;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: M0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3578k implements InterfaceC7197g, InterfaceC18264d, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public final Object f12031a;

    public /* synthetic */ C3578k(Object obj) {
        this.f12031a = obj;
    }

    @Override // p620ea.InterfaceC18264d
    /* JADX INFO: renamed from: a */
    public String mo5518a(String playlistName) {
        C19981l.m26525g(playlistName, "playlistName");
        String string = ((Context) this.f12031a).getString(R.string.queue_playing_from, playlistName);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    @Override // p620ea.InterfaceC18264d
    /* JADX INFO: renamed from: b */
    public String mo5519b() {
        String string = ((Context) this.f12031a).getString(R.string.autoplay_header_subtitle);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f12031a;
        proxyBillingActivityV2.getClass();
        Intent intent = c18832a.f60506b;
        int i10 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38206d0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (c18832a.f60505a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // p620ea.InterfaceC18264d
    /* JADX INFO: renamed from: d */
    public String mo5520d(boolean z10, boolean z11, String str, int i10, int i11) {
        Context context = (Context) this.f12031a;
        if (str == null || z11) {
            String string = context.getString(R.string.repeat_mode_indicator_has_queue_section_with_multiple_container, Integer.valueOf(i10));
            C19981l.m26522d(string);
            return string;
        }
        if (z10) {
            String string2 = context.getString(R.string.repeat_mode_indicator_has_queue_section_with_one_container, str, Integer.valueOf(i11));
            C19981l.m26522d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.repeat_mode_indicator_no_queue_section, str);
        C19981l.m26522d(string3);
        return string3;
    }

    @Override // p620ea.InterfaceC18264d
    /* JADX INFO: renamed from: e */
    public String mo5521e(int i10) {
        String quantityString = ((Context) this.f12031a).getResources().getQuantityString(R.plurals.number_of_more_songs, i10, Integer.valueOf(i10));
        C19981l.m26524f(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* JADX INFO: renamed from: f */
    public float m5522f(View view, String str) {
        HashMap map;
        float[] fArr;
        HashMap map2 = (HashMap) this.f12031a;
        if (map2.containsKey(view) && (map = (HashMap) map2.get(view)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    @Override // p452Ve.InterfaceC7197g
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ((InterfaceC7198h) this.f12031a).onCanceled();
    }

    public C3578k(C1000b c1000b, InterfaceC7198h interfaceC7198h) {
        this.f12031a = interfaceC7198h;
        Objects.requireNonNull(c1000b);
    }

    public C3578k() {
        this.f12031a = new HashMap();
    }

    public C3578k(long[] jArr) {
        C1177D c1177d;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            c1177d = new C1177D(jArrCopyOf.length);
            int i10 = c1177d.f3672b;
            if (i10 >= 0) {
                if (jArrCopyOf.length != 0) {
                    int length = jArrCopyOf.length + i10;
                    long[] jArr2 = c1177d.f3671a;
                    if (jArr2.length < length) {
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        C19981l.m26524f(jArrCopyOf2, "copyOf(...)");
                        c1177d.f3671a = jArrCopyOf2;
                    }
                    long[] jArr3 = c1177d.f3671a;
                    int i11 = c1177d.f3672b;
                    if (i10 != i11) {
                        C20236f0.m26728j(jArr3, jArr3, jArrCopyOf.length + i10, i10, i11);
                    }
                    C20236f0.m26728j(jArrCopyOf, jArr3, i10, 0, jArrCopyOf.length);
                    c1177d.f3672b += jArrCopyOf.length;
                }
            } else {
                C0911a.m1580m("");
                throw null;
            }
        } else {
            c1177d = new C1177D(16);
        }
        this.f12031a = c1177d;
    }
}
