package M0;

import F.D;
import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.music.R;
import com.google.android.gms.internal.play_billing.C;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Ve.g, p100ea.d, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11891a;

    public /* synthetic */ k(Object obj) {
        this.f11891a = obj;
    }

    @Override // p100ea.d
    public String a(String playlistName) {
        kotlin.jvm.internal.l.g(playlistName, "playlistName");
        String string = ((Context) this.f11891a).getString(R.string.queue_playing_from, playlistName);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    @Override // p100ea.d
    public String b() {
        String string = ((Context) this.f11891a).getString(R.string.autoplay_header_subtitle);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f11891a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f58946b;
        int i10 = C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37617d0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (aVar.f58945a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // p100ea.d
    public String d(boolean z10, boolean z11, String str, int i10, int i11) {
        Context context = (Context) this.f11891a;
        if (str == null || z11) {
            String string = context.getString(R.string.repeat_mode_indicator_has_queue_section_with_multiple_container, Integer.valueOf(i10));
            kotlin.jvm.internal.l.d(string);
            return string;
        }
        if (z10) {
            String string2 = context.getString(R.string.repeat_mode_indicator_has_queue_section_with_one_container, str, Integer.valueOf(i11));
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.repeat_mode_indicator_no_queue_section, str);
        kotlin.jvm.internal.l.d(string3);
        return string3;
    }

    @Override // p100ea.d
    public String e(int i10) {
        String quantityString = ((Context) this.f11891a).getResources().getQuantityString(R.plurals.number_of_more_songs, i10, Integer.valueOf(i10));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public float f(View view, String str) {
        HashMap map;
        float[] fArr;
        HashMap map2 = (HashMap) this.f11891a;
        if (map2.containsKey(view) && (map = (HashMap) map2.get(view)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    @Override // Ve.g
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ((Ve.h) this.f11891a).onCanceled();
    }

    public k(E5.b bVar, Ve.h hVar) {
        this.f11891a = hVar;
        Objects.requireNonNull(bVar);
    }

    public k() {
        this.f11891a = new HashMap();
    }

    public k(long[] jArr) {
        D d10;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            d10 = new D(jArrCopyOf.length);
            int i10 = d10.f3662b;
            if (i10 >= 0) {
                if (jArrCopyOf.length != 0) {
                    int length = jArrCopyOf.length + i10;
                    long[] jArr2 = d10.f3661a;
                    if (jArr2.length < length) {
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        kotlin.jvm.internal.l.f(jArrCopyOf2, "copyOf(...)");
                        d10.f3661a = jArrCopyOf2;
                    }
                    long[] jArr3 = d10.f3661a;
                    int i11 = d10.f3662b;
                    if (i10 != i11) {
                        C5335f0.j(jArr3, jArr3, jArrCopyOf.length + i10, i10, i11);
                    }
                    C5335f0.j(jArrCopyOf, jArr3, i10, 0, jArrCopyOf.length);
                    d10.f3662b += jArrCopyOf.length;
                }
            } else {
                E.a.m("");
                throw null;
            }
        } else {
            d10 = new D(16);
        }
        this.f11891a = d10;
    }
}
