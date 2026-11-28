package Ki;

import java.lang.reflect.Member;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o extends C5267k implements p308oi.l<Member, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f11255a = new o(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);

    @Override // p308oi.l
    public final Boolean invoke(Member member) {
        Member p8 = member;
        kotlin.jvm.internal.l.g(p8, "p0");
        return Boolean.valueOf(p8.isSynthetic());
    }
}
