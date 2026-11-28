package p038be;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;
import p060ce.W;
import p146ge.n;
import p227ke.k;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: renamed from: be.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3116e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f35987a = 0;

    /* JADX INFO: renamed from: be.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends k {
        C3115d L();

        String f();

        boolean n();

        String r();
    }

    /* JADX INFO: renamed from: be.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ke.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CastDevice f35988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final W f35989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f35990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f35991d = UUID.randomUUID().toString();

        /* JADX INFO: renamed from: be.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CastDevice f35992a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final W f35993b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Bundle f35994c;

            public a(CastDevice castDevice, W w) {
                C5538m.i(castDevice, "CastDevice parameter cannot be null");
                this.f35992a = castDevice;
                this.f35993b = w;
            }
        }

        public /* synthetic */ b(a aVar) {
            this.f35988a = aVar.f35992a;
            this.f35989b = aVar.f35993b;
            this.f35990c = aVar.f35994c;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!C5537l.a(this.f35988a, bVar.f35988a)) {
                return false;
            }
            Bundle bundle = this.f35990c;
            Bundle bundle2 = bVar.f35990c;
            if (bundle != null && bundle2 != null) {
                if (bundle.size() != bundle2.size()) {
                    return false;
                }
                Set<String> setKeySet = bundle.keySet();
                if (!setKeySet.containsAll(bundle2.keySet())) {
                    return false;
                }
                for (String str : setKeySet) {
                    if (!C5537l.a(bundle.get(str), bundle2.get(str))) {
                        return false;
                    }
                }
            } else if (bundle != bundle2) {
                return false;
            }
            return C5537l.a(this.f35991d, bVar.f35991d);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f35988a, this.f35990c, 0, this.f35991d});
        }
    }

    /* JADX INFO: renamed from: be.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void onMessageReceived(CastDevice castDevice, String str, String str2);
    }

    static {
        new j0();
        ke.a.g gVar = n.f58791a;
    }

    /* JADX INFO: renamed from: be.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public void onApplicationStatusChanged() {
        }

        public void onDeviceNameChanged() {
        }

        public void onVolumeChanged() {
        }

        public void onActiveInputStateChanged(int i10) {
        }

        public void onApplicationDisconnected(int i10) {
        }

        public void onApplicationMetadataChanged(C3115d c3115d) {
        }

        public void onStandbyStateChanged(int i10) {
        }
    }
}
