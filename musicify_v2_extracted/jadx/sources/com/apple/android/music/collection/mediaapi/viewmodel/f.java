package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f APPROVE_COLLAB_REQUEST;
    public static final f INVITATION_UPSELL;
    public static final f JOIN_UPSELL_CLOSEINVITATION;
    public static final f JOIN_UPSELL_OPENINVITATION;

    static {
        f fVar = new f("INVITATION_UPSELL", 0);
        INVITATION_UPSELL = fVar;
        f fVar2 = new f("JOIN_UPSELL_OPENINVITATION", 1);
        JOIN_UPSELL_OPENINVITATION = fVar2;
        f fVar3 = new f("JOIN_UPSELL_CLOSEINVITATION", 2);
        JOIN_UPSELL_CLOSEINVITATION = fVar3;
        f fVar4 = new f("APPROVE_COLLAB_REQUEST", 3);
        APPROVE_COLLAB_REQUEST = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        $VALUES = fVarArr;
        $ENTRIES = C4609h0.e(fVarArr);
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
