package androidx.car.app.navigation.model;

import androidx.car.app.model.CarText;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p195J3.C2501h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Trip {
    private final CarText mCurrentRoad;
    private final List<TravelEstimate> mDestinationTravelEstimates;
    private final List<Destination> mDestinations;
    private final boolean mIsLoading;
    private final List<TravelEstimate> mStepTravelEstimates;
    private final List<Step> mSteps;

    /* JADX INFO: renamed from: androidx.car.app.navigation.model.Trip$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8784a {
    }

    public Trip(C8784a c8784a) {
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Trip)) {
            return false;
        }
        Trip trip = (Trip) obj;
        return Objects.equals(this.mDestinations, trip.mDestinations) && Objects.equals(this.mSteps, trip.mSteps) && Objects.equals(this.mDestinationTravelEstimates, trip.mDestinationTravelEstimates) && Objects.equals(this.mStepTravelEstimates, trip.mStepTravelEstimates) && Objects.equals(this.mCurrentRoad, trip.mCurrentRoad) && Boolean.valueOf(this.mIsLoading).equals(Boolean.valueOf(trip.mIsLoading));
    }

    public CarText getCurrentRoad() {
        return this.mCurrentRoad;
    }

    public List<TravelEstimate> getDestinationTravelEstimates() {
        List<TravelEstimate> list = this.mDestinationTravelEstimates;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public List<Destination> getDestinations() {
        List<Destination> list = this.mDestinations;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public List<TravelEstimate> getStepTravelEstimates() {
        List<TravelEstimate> list = this.mStepTravelEstimates;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public List<Step> getSteps() {
        List<Step> list = this.mSteps;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public int hashCode() {
        return Objects.hash(this.mDestinations, this.mSteps, this.mDestinationTravelEstimates, this.mStepTravelEstimates, this.mCurrentRoad);
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ destinations : ");
        sb2.append(this.mDestinations.toString());
        sb2.append(", steps: ");
        sb2.append(this.mSteps.toString());
        sb2.append(", dest estimates: ");
        sb2.append(this.mDestinationTravelEstimates.toString());
        sb2.append(", step estimates: ");
        sb2.append(this.mStepTravelEstimates.toString());
        sb2.append(", road: ");
        sb2.append(CarText.toShortString(this.mCurrentRoad));
        sb2.append(", isLoading: ");
        return C2501h.m3991b(sb2, this.mIsLoading, "]");
    }

    private Trip() {
        List list = Collections.EMPTY_LIST;
        this.mDestinations = list;
        this.mSteps = list;
        this.mDestinationTravelEstimates = list;
        this.mStepTravelEstimates = list;
        this.mCurrentRoad = null;
        this.mIsLoading = false;
    }
}
