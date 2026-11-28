package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioMediaItemCollection extends com.apple.android.music.playback.model.RadioMediaItem {
    private static final java.lang.String TAG = "RadioMediaItemCollection";
    java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> flavorToRadioMediaItemMap;

    public RadioMediaItemCollection() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.flavorToRadioMediaItemMap = r0
            return
    }

    public RadioMediaItemCollection(com.apple.android.music.playback.model.PlayerRadioStation r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.flavorToRadioMediaItemMap = r1
            return
    }

    public void addRadioMediaItem(com.apple.android.music.playback.model.RadioMediaItem r1, java.lang.String r2) {
            r0 = this;
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> r0 = r0.flavorToRadioMediaItemMap
            r0.put(r2, r1)
            return
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerRadioMediaItem
    public com.apple.android.music.playback.model.PlayerMediaItem getMediaItem(java.lang.String[] r7) {
            r6 = this;
            int r0 = r7.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto L59
            r3 = r7[r2]
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> r4 = r6.flavorToRadioMediaItemMap
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L56
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.util.Arrays.toString(r7)
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            r5.equalsIgnoreCase(r3)
            java.lang.Object r5 = r1.getValue()
            com.apple.android.music.playback.model.RadioMediaItem r5 = (com.apple.android.music.playback.model.RadioMediaItem) r5
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r5 = r5.getStreamType()
            r5.name()
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r5.equalsIgnoreCase(r3)
            if (r5 == 0) goto L4f
            java.lang.Object r6 = r1.getValue()
            com.apple.android.music.playback.model.PlayerMediaItem r6 = (com.apple.android.music.playback.model.PlayerMediaItem) r6
            return r6
        L4f:
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = (com.apple.android.music.playback.model.PlayerMediaItem) r1
            goto L11
        L56:
            int r2 = r2 + 1
            goto L3
        L59:
            return r1
    }

    public com.apple.android.music.playback.model.PlayerMediaItem getMediaItemOfType(com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType r3) {
            r2 = this;
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> r2 = r2.flavorToRadioMediaItemMap
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.playback.model.RadioMediaItem r1 = (com.apple.android.music.playback.model.RadioMediaItem) r1
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = r1.getStreamType()
            if (r1 != r3) goto La
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = (com.apple.android.music.playback.model.PlayerMediaItem) r2
            return r2
        L29:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getTitle() {
            r2 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r2.mStoreItem
            if (r0 == 0) goto L11
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto L11
            com.apple.android.music.playback.model.StoreMediaItem r2 = r2.mStoreItem
            java.lang.String r2 = r2.getTitle()
            return r2
        L11:
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> r0 = r2.flavorToRadioMediaItemMap
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.playback.model.RadioMediaItem r2 = (com.apple.android.music.playback.model.RadioMediaItem) r2
            java.lang.String r2 = r2.getTitle()
            return r2
        L32:
            java.lang.String r2 = super.getTitle()
            return r2
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r1) throws java.lang.ClassNotFoundException, java.io.IOException {
            r0 = this;
            super.readExternal(r1)
            java.lang.Object r1 = r1.readObject()
            java.util.HashMap r1 = (java.util.HashMap) r1
            r0.flavorToRadioMediaItemMap = r1
            return
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r1) throws java.io.IOException {
            r0 = this;
            super.writeExternal(r1)
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.RadioMediaItem> r0 = r0.flavorToRadioMediaItemMap
            r1.writeObject(r0)
            return
    }
}
