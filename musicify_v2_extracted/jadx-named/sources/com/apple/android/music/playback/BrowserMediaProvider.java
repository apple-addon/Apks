package com.apple.android.music.playback;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p987z3.C25744w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/playback/BrowserMediaProvider;", "", "", "parentId", "", "canProvideMediaForParentId", "(Ljava/lang/String;)Z", "", "Lz3/w;", "provideMediaForParentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface BrowserMediaProvider {
    boolean canProvideMediaForParentId(String parentId);

    Object provideMediaForParentId(String str, Continuation<? super List<C25744w>> continuation);
}
