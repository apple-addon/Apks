package p118F9;

import android.os.Bundle;
import android.util.JsonReader;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import p003A3.C0051f;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p786o1.InterfaceC21000g;
import p978yg.C25408d;
import p984z0.InterfaceC25604n;
import p999zg.C25914a;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1360f implements InterfaceC0875g, TextInputLayout.InterfaceC17686e, C0549w.a, InterfaceC21642d, ExtractorsFactory, C25914a.a {
    /* JADX INFO: renamed from: b */
    public static Bundle m2287b(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i10);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static void m2288d(int i10, InterfaceC25604n interfaceC25604n, int i11, InterfaceC21000g.a.b bVar) {
        interfaceC25604n.mo31830t(Integer.valueOf(i10));
        interfaceC25604n.mo31811a(Integer.valueOf(i11), bVar);
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null libraryName");
                    }
                    break;
                    break;
                case "arch":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null arch");
                    }
                    break;
                    break;
                case "buildId":
                    strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildId");
                    }
                    break;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null && strNextString3 != null) {
            return new C25408d(strNextString, strNextString2, strNextString3);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" arch");
        }
        if (strNextString2 == null) {
            sb2.append(" libraryName");
        }
        if (strNextString3 == null) {
            sb2.append(" buildId");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return new C10530b((AbstractC10525l) obj);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseSessionsRegistrar.getComponents$lambda$4(c21660v);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return WavExtractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
