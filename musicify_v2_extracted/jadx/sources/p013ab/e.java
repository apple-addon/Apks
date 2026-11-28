package p013ab;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e follow;
    public static final e invite;
    public static final e removeFollowRequest;
    public static final e unblock;
    public static final e unfollow;

    static {
        e eVar = new e("follow", 0);
        follow = eVar;
        e eVar2 = new e("unfollow", 1);
        unfollow = eVar2;
        e eVar3 = new e("removeFollowRequest", 2);
        removeFollowRequest = eVar3;
        e eVar4 = new e("unblock", 3);
        unblock = eVar4;
        e eVar5 = new e("invite", 4);
        invite = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        $VALUES = eVarArr;
        $ENTRIES = C4609h0.e(eVarArr);
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
