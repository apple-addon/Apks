package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\rJ\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/queue/QueueSectionWindow;", "Ljava/io/Externalizable;", "startIndex", "", "endIndex", "<init>", "(II)V", "()V", "value", "getEndIndex", "()I", "getStartIndex", "onItemsAdded", "", "insertionIndex", "numItems", "onItemIndexRemoved", "", "removedIndex", "onPlayingIndexChanged", "prevIndex", "newIndex", "onItemMoved", "sourceItemIndex", "targetItemIndex", "isEmpty", "contains", "idx", "reset", "resetIfInvalid", "isValid", "toString", "", "writeExternal", "out", "Ljava/io/ObjectOutput;", "readExternal", "in", "Ljava/io/ObjectInput;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueueSectionWindow implements java.io.Externalizable {
    private int endIndex;
    private int startIndex;

    public QueueSectionWindow() {
            r1 = this;
            r0 = -1
            r1.<init>(r0, r0)
            return
    }

    public QueueSectionWindow(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.endIndex = r2
            r0.startIndex = r1
            return
    }

    private final boolean isValid() {
            r4 = this;
            int r0 = r4.startIndex
            r1 = 0
            r2 = -1
            if (r0 != r2) goto La
            int r3 = r4.endIndex
            if (r3 != r2) goto L10
        La:
            if (r0 == r2) goto L11
            int r3 = r4.endIndex
            if (r3 != r2) goto L11
        L10:
            return r1
        L11:
            int r4 = r4.endIndex
            if (r4 >= r0) goto L16
            return r1
        L16:
            r4 = 1
            return r4
    }

    private final void resetIfInvalid() {
            r1 = this;
            boolean r0 = r1.isValid()
            if (r0 != 0) goto L9
            r1.reset()
        L9:
            return
    }

    public final boolean contains(int r3) {
            r2 = this;
            boolean r0 = r2.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r2.startIndex
            int r2 = r2.endIndex
            if (r3 > r2) goto L12
            if (r0 > r3) goto L12
            r2 = 1
            return r2
        L12:
            return r1
    }

    public final int getEndIndex() {
            r0 = this;
            int r0 = r0.endIndex
            return r0
    }

    public final int getStartIndex() {
            r0 = this;
            int r0 = r0.startIndex
            return r0
    }

    public final boolean isEmpty() {
            r2 = this;
            int r0 = r2.startIndex
            r1 = -1
            if (r0 != r1) goto Lb
            int r2 = r2.endIndex
            if (r2 != r1) goto Lb
            r2 = 1
            return r2
        Lb:
            r2 = 0
            return r2
    }

    public final boolean onItemIndexRemoved(int r5) {
            r4 = this;
            boolean r0 = r4.contains(r5)
            if (r0 == 0) goto Lf
            int r1 = r4.endIndex
            int r1 = r1 + (-1)
            r4.endIndex = r1
            r4.resetIfInvalid()
        Lf:
            int r1 = r4.startIndex
            r2 = 0
            r3 = 1
            if (r5 >= r1) goto L17
            r5 = r3
            goto L18
        L17:
            r5 = r2
        L18:
            if (r5 == 0) goto L27
            int r1 = r1 + (-1)
            r4.startIndex = r1
            int r1 = r4.endIndex
            int r1 = r1 + (-1)
            r4.endIndex = r1
            r4.resetIfInvalid()
        L27:
            if (r0 != 0) goto L2d
            if (r5 == 0) goto L2c
            goto L2d
        L2c:
            return r2
        L2d:
            return r3
    }

    public final boolean onItemMoved(int r4, int r5) {
            r3 = this;
            boolean r0 = r3.contains(r4)
            boolean r1 = r3.contains(r5)
            r2 = 1
            if (r0 == 0) goto L11
            if (r1 != 0) goto L11
            r3.onItemIndexRemoved(r4)
            return r2
        L11:
            if (r0 != 0) goto L19
            if (r1 == 0) goto L19
            r3.onItemsAdded(r5, r2)
            return r2
        L19:
            r3 = 0
            return r3
    }

    public final void onItemsAdded(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            r1.startIndex = r2
            int r2 = r2 + r3
            int r2 = r2 + (-1)
            r1.endIndex = r2
            return
        Le:
            int r2 = r1.endIndex
            int r2 = r2 + r3
            r1.endIndex = r2
            return
    }

    public final boolean onPlayingIndexChanged(int r3, int r4) {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc
            int r1 = r4 + 1
            if (r3 == r1) goto Lc
            r2 = 0
            return r2
        Lc:
            r1 = 1
            int r4 = r4 + r1
            r2.startIndex = r4
            if (r0 == 0) goto L16
            if (r3 != r4) goto L16
            r2.endIndex = r3
        L16:
            r2.resetIfInvalid()
            return r1
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) {
            r2 = this;
            r0 = -1
            if (r3 == 0) goto L8
            int r1 = r3.readInt()
            goto L9
        L8:
            r1 = r0
        L9:
            r2.startIndex = r1
            if (r3 == 0) goto L11
            int r0 = r3.readInt()
        L11:
            r2.endIndex = r0
            return
    }

    public final void reset() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            r0 = -1
            r1.startIndex = r0
            r1.endIndex = r0
            return
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.startIndex
            int r4 = r4.endIndex
            java.lang.String r1 = "["
            java.lang.String r2 = ", "
            java.lang.String r3 = "]"
            java.lang.String r4 = B3.b.a(r1, r0, r2, r4, r3)
            return r4
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) {
            r1 = this;
            if (r2 == 0) goto L7
            int r0 = r1.startIndex
            r2.writeInt(r0)
        L7:
            if (r2 == 0) goto Le
            int r1 = r1.endIndex
            r2.writeInt(r1)
        Le:
            return
    }
}
