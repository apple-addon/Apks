package p118F9;

import android.os.Bundle;
import android.util.Base64;
import android.util.JsonReader;
import androidx.media3.exoplayer.drm.C9223v;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import p003A3.C0051f;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p196J4.C2806x;
import p978yg.C25411g;
import p999zg.C25914a;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1361g implements InterfaceC0875g, InterfaceC21642d, C0549w.a, InterfaceC0540o, C25914a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4135a;

    public /* synthetic */ C1361g(int i10) {
        this.f4135a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m2290b(float f10, int i10, int i11) {
        return (Float.hashCode(f10) + i10) * i11;
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m2291d(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        byte[] bArrDecode = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null filename");
                }
            } else if (strNextName.equals("contents")) {
                bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                if (bArrDecode == null) {
                    throw new NullPointerException("Null contents");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && bArrDecode != null) {
            return new C25411g(strNextString, bArrDecode);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" filename");
        }
        if (bArrDecode == null) {
            sb2.append(" contents");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f4135a) {
            case 4:
                ((C2806x.a) obj).getClass();
                break;
            default:
                ((C2751n4) obj).mo4118l();
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return new C10530b((AbstractC10525l) obj);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        switch (this.f4135a) {
            case 1:
                return TransportRegistrar.lambda$getComponents$0(c21660v);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$5(c21660v);
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1361g(InterfaceC2489b.a aVar, C9223v c9223v) {
        this.f4135a = 3;
    }
}
