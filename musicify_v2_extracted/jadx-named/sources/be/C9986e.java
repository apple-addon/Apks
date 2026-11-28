package be;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import ge.C18744n;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;
import ke.C19920a;
import ke.InterfaceC19930k;
import ne.C20854l;
import ne.C20856m;
import p582ce.C10306W;

/* JADX INFO: renamed from: be.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9986e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f36545a = 0;

    /* JADX INFO: renamed from: be.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC19930k {
        /* JADX INFO: renamed from: L */
        C9984d mo14230L();

        /* JADX INFO: renamed from: f */
        String mo14231f();

        /* JADX INFO: renamed from: n */
        boolean mo14232n();

        /* JADX INFO: renamed from: r */
        String mo14233r();
    }

    /* JADX INFO: renamed from: be.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements C19920a.d {

        /* JADX INFO: renamed from: a */
        public final CastDevice f36546a;

        /* JADX INFO: renamed from: b */
        public final C10306W f36547b;

        /* JADX INFO: renamed from: c */
        public final Bundle f36548c;

        /* JADX INFO: renamed from: d */
        public final String f36549d = UUID.randomUUID().toString();

        /* JADX INFO: renamed from: be.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final CastDevice f36550a;

            /* JADX INFO: renamed from: b */
            public final C10306W f36551b;

            /* JADX INFO: renamed from: c */
            public Bundle f36552c;

            public a(CastDevice castDevice, C10306W c10306w) {
                C20856m.m27428i(castDevice, "CastDevice parameter cannot be null");
                this.f36550a = castDevice;
                this.f36551b = c10306w;
            }
        }

        public /* synthetic */ b(a aVar) {
            this.f36546a = aVar.f36550a;
            this.f36547b = aVar.f36551b;
            this.f36548c = aVar.f36552c;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!C20854l.m27418a(this.f36546a, bVar.f36546a)) {
                return false;
            }
            Bundle bundle = this.f36548c;
            Bundle bundle2 = bVar.f36548c;
            if (bundle != null && bundle2 != null) {
                if (bundle.size() != bundle2.size()) {
                    return false;
                }
                Set<String> setKeySet = bundle.keySet();
                if (!setKeySet.containsAll(bundle2.keySet())) {
                    return false;
                }
                for (String str : setKeySet) {
                    if (!C20854l.m27418a(bundle.get(str), bundle2.get(str))) {
                        return false;
                    }
                }
            } else if (bundle != bundle2) {
                return false;
            }
            return C20854l.m27418a(this.f36549d, bVar.f36549d);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f36546a, this.f36548c, 0, this.f36549d});
        }
    }

    /* JADX INFO: renamed from: be.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void onMessageReceived(CastDevice castDevice, String str, String str2);
    }

    static {
        new C9997j0();
        C19920a.g gVar = C18744n.f60349a;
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

        public void onApplicationMetadataChanged(C9984d c9984d) {
        }

        public void onStandbyStateChanged(int i10) {
        }
    }
}
