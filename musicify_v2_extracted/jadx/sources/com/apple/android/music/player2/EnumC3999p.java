package com.apple.android.music.player2;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.player2.p[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.player2.p[]) from 0x004d: INVOKE (r0v1 com.apple.android.music.player2.p[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:78)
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
/* JADX INFO: renamed from: com.apple.android.music.player2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3999p implements l0 {
    ON(R.id.player_subtitles_action_on, R.string.on, false, false),
    OFF(R.id.player_subtitles_action_off, R.string.off, true, false),
    LANGUAGE(R.id.player_subtitles_menu_language, R.string.video_player_subtitle_language_menu, false, true),
    STYLE(R.id.player_subtitles_menu_style, R.string.video_player_subtitle_style_menu, false, true);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final boolean hasBottomDivider;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f47448id;
    private final boolean isMenu;
    private final int title;
    public static final a Companion = new a();
    private static final String TAG = EnumC3999p.class.getSimpleName();

    /* JADX INFO: renamed from: com.apple.android.music.player2.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C4609h0.e(new EnumC3999p[]{r0, r1, r2, r3});
    }

    public EnumC3999p(int i10, int i11, boolean z10, boolean z11) {
        super(str, i);
        this.f47448id = i10;
        this.title = i11;
        this.hasBottomDivider = z10;
        this.isMenu = z11;
    }

    public static EnumC3999p valueOf(String str) {
        return (EnumC3999p) Enum.valueOf(EnumC3999p.class, str);
    }

    public static EnumC3999p[] values() {
        return (EnumC3999p[]) $VALUES.clone();
    }

    public final boolean a() {
        return this.hasBottomDivider;
    }

    public final boolean e() {
        return this.isMenu;
    }

    @Override // com.apple.android.music.player2.l0
    public final int getId() {
        return this.f47448id;
    }

    @Override // com.apple.android.music.player2.l0
    public final int getTitle() {
        return this.title;
    }
}
