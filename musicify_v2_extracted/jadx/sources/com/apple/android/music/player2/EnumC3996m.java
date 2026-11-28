package com.apple.android.music.player2;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.player2.m[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.player2.m[]) from 0x003f: INVOKE (r0v1 com.apple.android.music.player2.m[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:64)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.apple.android.music.player2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3996m implements l0 {
    OVERFLOW(R.id.player_options_menu, R.string.video_player_options, R.drawable.ic_video_player_contextual_menu),
    LANGUAGES(R.id.player_languages_menu, R.string.video_player_languages, R.drawable.ic_video_player_language),
    SUBTITLES(R.id.player_subtitles_menu_main, R.string.video_player_subtitles, R.drawable.ic_video_player_subtitles);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final int icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f47437id;
    private final int title;

    static {
        $ENTRIES = C4609h0.e(enumC3996mArr);
    }

    public EnumC3996m(int i10, int i11, int i12) {
        super(str, i);
        this.f47437id = i10;
        this.title = i11;
        this.icon = i12;
    }

    public static p169hi.a<EnumC3996m> a() {
        return $ENTRIES;
    }

    public static EnumC3996m valueOf(String str) {
        return (EnumC3996m) Enum.valueOf(EnumC3996m.class, str);
    }

    public static EnumC3996m[] values() {
        return (EnumC3996m[]) $VALUES.clone();
    }

    public final int e() {
        return this.icon;
    }

    @Override // com.apple.android.music.player2.l0
    public final int getId() {
        return this.f47437id;
    }

    @Override // com.apple.android.music.player2.l0
    public final int getTitle() {
        return this.title;
    }
}
