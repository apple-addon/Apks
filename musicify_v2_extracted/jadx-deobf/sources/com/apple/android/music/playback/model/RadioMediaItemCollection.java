package com.apple.android.music.playback.model;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioMediaItemCollection extends RadioMediaItem {
    private static final String TAG = "RadioMediaItemCollection";
    HashMap<String, RadioMediaItem> flavorToRadioMediaItemMap;

    public RadioMediaItemCollection() {
        this.flavorToRadioMediaItemMap = null;
    }

    public void addRadioMediaItem(RadioMediaItem radioMediaItem, String str) {
        this.flavorToRadioMediaItemMap.put(str, radioMediaItem);
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerRadioMediaItem
    public PlayerMediaItem getMediaItem(String[] strArr) {
        RadioMediaItem value = null;
        for (String str : strArr) {
            for (Map.Entry<String, RadioMediaItem> entry : this.flavorToRadioMediaItemMap.entrySet()) {
                Arrays.toString(strArr);
                entry.getKey();
                entry.getKey().equalsIgnoreCase(str);
                entry.getValue().getStreamType().name();
                if (entry.getKey().equalsIgnoreCase(str)) {
                    return entry.getValue();
                }
                value = entry.getValue();
            }
        }
        return value;
    }

    public PlayerMediaItem getMediaItemOfType(PlayerRadioMediaItem.StreamType streamType) {
        for (Map.Entry<String, RadioMediaItem> entry : this.flavorToRadioMediaItemMap.entrySet()) {
            if (entry.getValue().getStreamType() == streamType) {
                return entry.getValue();
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getTitle() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null && storeMediaItem.getTitle() != null) {
            return this.mStoreItem.getTitle();
        }
        Iterator<Map.Entry<String, RadioMediaItem>> it = this.flavorToRadioMediaItemMap.entrySet().iterator();
        return it.hasNext() ? it.next().getValue().getTitle() : super.getTitle();
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws ClassNotFoundException, IOException {
        super.readExternal(objectInput);
        this.flavorToRadioMediaItemMap = (HashMap) objectInput.readObject();
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        objectOutput.writeObject(this.flavorToRadioMediaItemMap);
    }

    public RadioMediaItemCollection(PlayerRadioStation playerRadioStation) {
        super(playerRadioStation);
        this.flavorToRadioMediaItemMap = new HashMap<>();
    }
}
