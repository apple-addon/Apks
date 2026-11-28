package p973ya;

import androidx.lifecycle.InterfaceC9131C;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C13641a;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p487Xa.C7753b;
import p829q8.C22245W2;

/* JADX INFO: renamed from: ya.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C25359k {

    /* JADX INFO: renamed from: a */
    public final C7753b f87039a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9131C f87040b;

    /* JADX INFO: renamed from: c */
    public final C22245W2 f87041c = new C22245W2();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f87042d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final a f87043e = new a();

    /* JADX INFO: renamed from: f */
    public C13641a f87044f = C13641a.f47589g;

    /* JADX INFO: renamed from: g */
    public String f87045g;

    /* JADX INFO: renamed from: h */
    public boolean f87046h;

    /* JADX INFO: renamed from: i */
    public int f87047i;

    /* JADX INFO: renamed from: ya.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10413c0 {
        public a() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            C25359k.this.f87042d.clear();
        }
    }

    public C25359k(C7753b c7753b, InterfaceC9131C interfaceC9131C) {
        this.f87039a = c7753b;
        this.f87040b = interfaceC9131C;
    }

    /* JADX INFO: renamed from: a */
    public final String m31387a(MediaEntity mediaEntity) {
        LinkedHashMap linkedHashMap = this.f87042d;
        Object obj = linkedHashMap.get(mediaEntity != null ? mediaEntity.getId() : null);
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Number) obj).intValue() + 1;
        linkedHashMap.put(mediaEntity != null ? mediaEntity.getId() : null, Integer.valueOf(iIntValue));
        return "entity: " + (mediaEntity != null ? mediaEntity.getId() : null) + "-" + iIntValue;
    }

    /* JADX INFO: renamed from: b */
    public final int m31388b(int i10) {
        int i11 = i10 - this.f87047i;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }
}
