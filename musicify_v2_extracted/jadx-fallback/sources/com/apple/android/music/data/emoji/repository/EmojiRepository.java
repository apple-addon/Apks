package com.apple.android.music.data.emoji.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJS\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016JY\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0018\u0010\u0019JO\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\fH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "", "", "isEmojiAvailableLocally", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromLocalAsset", "", "importEmojis", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureEmojiWorkerIsRunning", "()V", "", "", "names", "", "groupIds", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getEmojiGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getEmojiSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "isLastEmojiFetchComplete", "codePoint", "insertRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiRepository {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Qj.InterfaceC1832g getEmojiGroups$default(com.apple.android.music.data.emoji.repository.EmojiRepository r0, java.lang.String[] r1, java.lang.Integer[] r2, boolean r3, boolean r4, java.lang.String r5, int r6, java.lang.Object r7) {
                Qj.g r0 = com.apple.android.music.data.emoji.repository.EmojiRepository.getEmojiGroups$default(r0, r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        public static /* synthetic */ Qj.InterfaceC1832g getEmojiSubGroups$default(com.apple.android.music.data.emoji.repository.EmojiRepository r0, java.lang.String[] r1, java.lang.Integer[] r2, java.lang.Integer[] r3, boolean r4, java.lang.String r5, int r6, java.lang.Object r7) {
                Qj.g r0 = com.apple.android.music.data.emoji.repository.EmojiRepository.getEmojiSubGroups$default(r0, r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        public static /* synthetic */ Qj.InterfaceC1832g getEmojis$default(com.apple.android.music.data.emoji.repository.EmojiRepository r0, java.lang.String[] r1, java.lang.Integer[] r2, java.lang.Integer[] r3, java.lang.String r4, int r5, java.lang.Object r6) {
                Qj.g r0 = com.apple.android.music.data.emoji.repository.EmojiRepository.getEmojis$default(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    static /* synthetic */ Qj.InterfaceC1832g getEmojiGroups$default(com.apple.android.music.data.emoji.repository.EmojiRepository r1, java.lang.String[] r2, java.lang.Integer[] r3, boolean r4, boolean r5, java.lang.String r6, int r7, java.lang.Object r8) {
            if (r8 != 0) goto L2a
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L9
            java.lang.String[] r2 = new java.lang.String[r0]
        L9:
            r8 = r7 & 2
            if (r8 == 0) goto Lf
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Lf:
            r8 = r7 & 4
            if (r8 == 0) goto L14
            r4 = r0
        L14:
            r8 = r7 & 8
            if (r8 == 0) goto L19
            r5 = r0
        L19:
            r7 = r7 & 16
            if (r7 == 0) goto L1f
            java.lang.String r6 = "OR"
        L1f:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            Qj.g r1 = r3.getEmojiGroups(r4, r5, r6, r7, r8)
            return r1
        L2a:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: getEmojiGroups"
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ Qj.InterfaceC1832g getEmojiSubGroups$default(com.apple.android.music.data.emoji.repository.EmojiRepository r1, java.lang.String[] r2, java.lang.Integer[] r3, java.lang.Integer[] r4, boolean r5, java.lang.String r6, int r7, java.lang.Object r8) {
            if (r8 != 0) goto L2b
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L9
            java.lang.String[] r2 = new java.lang.String[r0]
        L9:
            r8 = r7 & 2
            if (r8 == 0) goto Lf
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Lf:
            r8 = r7 & 4
            if (r8 == 0) goto L15
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
        L15:
            r8 = r7 & 8
            if (r8 == 0) goto L1a
            r5 = r0
        L1a:
            r7 = r7 & 16
            if (r7 == 0) goto L20
            java.lang.String r6 = "OR"
        L20:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            Qj.g r1 = r3.getEmojiSubGroups(r4, r5, r6, r7, r8)
            return r1
        L2b:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: getEmojiSubGroups"
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ Qj.InterfaceC1832g getEmojis$default(com.apple.android.music.data.emoji.repository.EmojiRepository r1, java.lang.String[] r2, java.lang.Integer[] r3, java.lang.Integer[] r4, java.lang.String r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L20
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L9
            java.lang.String[] r2 = new java.lang.String[r0]
        L9:
            r7 = r6 & 2
            if (r7 == 0) goto Lf
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Lf:
            r7 = r6 & 4
            if (r7 == 0) goto L15
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
        L15:
            r6 = r6 & 8
            if (r6 == 0) goto L1b
            java.lang.String r5 = "OR"
        L1b:
            Qj.g r1 = r1.getEmojis(r2, r3, r4, r5)
            return r1
        L20:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: getEmojis"
            r1.<init>(r2)
            throw r1
    }

    void ensureEmojiWorkerIsRunning();

    Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojiGroups(java.lang.String[] r1, java.lang.Integer[] r2, boolean r3, boolean r4, java.lang.String r5);

    Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojiSubGroups(java.lang.String[] r1, java.lang.Integer[] r2, java.lang.Integer[] r3, boolean r4, java.lang.String r5);

    Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojis(java.lang.String[] r1, java.lang.Integer[] r2, java.lang.Integer[] r3, java.lang.String r4);

    Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getRecentlyUsed();

    java.lang.Object importEmojis(boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    void insertRecentlyUsed(java.lang.String r1);

    java.lang.Object isEmojiAvailableLocally(kotlin.coroutines.Continuation<? super java.lang.Boolean> r1);

    java.lang.Object isLastEmojiFetchComplete(kotlin.coroutines.Continuation<? super java.lang.Boolean> r1);
}
