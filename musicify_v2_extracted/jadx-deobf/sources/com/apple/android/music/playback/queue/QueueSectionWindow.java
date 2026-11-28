package com.apple.android.music.playback.queue;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.Metadata;
import p025B3.C0230b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\rJ\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016R\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/QueueSectionWindow;", "Ljava/io/Externalizable;", "startIndex", "", "endIndex", "<init>", "(II)V", "()V", "value", "getEndIndex", "()I", "getStartIndex", "onItemsAdded", "", "insertionIndex", "numItems", "onItemIndexRemoved", "", "removedIndex", "onPlayingIndexChanged", "prevIndex", "newIndex", "onItemMoved", "sourceItemIndex", "targetItemIndex", "isEmpty", "contains", "idx", "reset", "resetIfInvalid", "isValid", "toString", "", "writeExternal", "out", "Ljava/io/ObjectOutput;", "readExternal", "in", "Ljava/io/ObjectInput;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class QueueSectionWindow implements Externalizable {
    private int endIndex;
    private int startIndex;

    public QueueSectionWindow(int i10, int i11) {
        this.endIndex = i11;
        this.startIndex = i10;
    }

    private final boolean isValid() {
        int i10 = this.startIndex;
        return (i10 != -1 || this.endIndex == -1) && (i10 == -1 || this.endIndex != -1) && this.endIndex >= i10;
    }

    private final void resetIfInvalid() {
        if (isValid()) {
            return;
        }
        reset();
    }

    public final boolean contains(int idx) {
        if (isEmpty()) {
            return false;
        }
        return idx <= this.endIndex && this.startIndex <= idx;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final boolean isEmpty() {
        return this.startIndex == -1 && this.endIndex == -1;
    }

    public final boolean onItemIndexRemoved(int removedIndex) {
        boolean zContains = contains(removedIndex);
        if (zContains) {
            this.endIndex--;
            resetIfInvalid();
        }
        int i10 = this.startIndex;
        boolean z10 = removedIndex < i10;
        if (z10) {
            this.startIndex = i10 - 1;
            this.endIndex--;
            resetIfInvalid();
        }
        return zContains || z10;
    }

    public final boolean onItemMoved(int sourceItemIndex, int targetItemIndex) {
        boolean zContains = contains(sourceItemIndex);
        boolean zContains2 = contains(targetItemIndex);
        if (zContains && !zContains2) {
            onItemIndexRemoved(sourceItemIndex);
            return true;
        }
        if (zContains || !zContains2) {
            return false;
        }
        onItemsAdded(targetItemIndex, 1);
        return true;
    }

    public final void onItemsAdded(int insertionIndex, int numItems) {
        if (!isEmpty()) {
            this.endIndex += numItems;
        } else {
            this.startIndex = insertionIndex;
            this.endIndex = (insertionIndex + numItems) - 1;
        }
    }

    public final boolean onPlayingIndexChanged(int prevIndex, int newIndex) {
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty && prevIndex != newIndex + 1) {
            return false;
        }
        int i10 = newIndex + 1;
        this.startIndex = i10;
        if (zIsEmpty && prevIndex == i10) {
            this.endIndex = prevIndex;
        }
        resetIfInvalid();
        return true;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput in) {
        this.startIndex = in != null ? in.readInt() : -1;
        this.endIndex = in != null ? in.readInt() : -1;
    }

    public final void reset() {
        if (isEmpty()) {
            return;
        }
        this.startIndex = -1;
        this.endIndex = -1;
    }

    public String toString() {
        return C0230b.m479a("[", this.startIndex, ", ", this.endIndex, "]");
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput out) throws IOException {
        if (out != null) {
            out.writeInt(this.startIndex);
        }
        if (out != null) {
            out.writeInt(this.endIndex);
        }
    }

    public QueueSectionWindow() {
        this(-1, -1);
    }
}
