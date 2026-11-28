package p262mb;

import F9.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f65189a = new c();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        ((c) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return j.b(j.b(j.b(j.b(j.b(j.b(j.b(j.b(Boolean.hashCode(false) * 31, 31, false), 31, false), 31, false), 31, false), 31, false), 31, false), 31, false), 31, false);
    }

    public final String toString() {
        return "NetworkSnapshot(isConnected=false, hasWifi=false, hasCellular=false, hasEthernet=false, hasVpn=false, isValidated=false, isMetered=false, isCaptivePortal=false, isBlocked=false, transport=null)";
    }
}
